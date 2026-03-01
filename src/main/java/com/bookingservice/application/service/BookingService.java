package com.bookingservice.application.service;

import com.bookingservice.application.port.in.*;
import com.bookingservice.application.port.out.BookingEventPublisherPort;
import com.bookingservice.application.port.out.BookingPort;
import com.bookingservice.domain.model.Booking;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class BookingService implements CreateBookingUseCase, ApplyBookingResultUseCase , GetBookingUseCase,ListBookingsUseCase,SearchBookingsUseCase,CancelBookingUseCase,ApplyBookingCancelResultUseCase {

    private final BookingPort bookingPort;
    private final BookingEventPublisherPort publisher;

    public BookingService(BookingPort bookingPort, BookingEventPublisherPort publisher) {
        this.bookingPort = bookingPort;
        this.publisher = publisher;
    }

    @Override
    public Booking create(CreateBookingCommand command) {
        Booking booking = Booking.createPending(command.availabilityId(), command.note());
        Booking saved = bookingPort.save(booking);

        // publish event async
        publisher.publishBookingRequested(saved.getId(), saved.getAvailabilityId(), saved.getNote());

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Booking> getById(UUID id) {
        return bookingPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> listAll() {
        return bookingPort.findAll();
    }

    @Override
    public void apply(ApplyBookingResultCommand command) {
        var bookingOpt = bookingPort.findById(command.bookingId());
        if (bookingOpt.isEmpty()) {
            // idempotenza: se arriva un risultato per booking non presente, ignoriamo
            return;
        }

        Booking booking = bookingOpt.get();

        Booking updated = switch (command.result()) {
            case "CONFIRMED" -> booking.confirm(command.detailJson());
            case "REJECTED"  -> booking.reject(command.reason());
            case "FAILED"    -> booking.fail(command.reason());
            default          -> booking.fail("INTERNAL_ERROR");
        };

        bookingPort.save(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> search(Optional<String> status, Optional<UUID> availabilityId) {
        if (availabilityId.isPresent() && status.isPresent()) {
            return bookingPort.findByAvailabilityIdAndStatus(availabilityId.get(), status.get());
        }
        if (availabilityId.isPresent()) {
            return bookingPort.findByAvailabilityId(availabilityId.get());
        }
        if (status.isPresent()) {
            return bookingPort.findByStatus(status.get());
        }
        return bookingPort.findAll();
    }

    @Override
    public void cancel(UUID bookingId) {
        var opt = bookingPort.findById(bookingId);
        if (opt.isEmpty()) return;

        var booking = opt.get();

        // Permettiamo cancel solo se era CONFIRMED (ha consumato capacity)
        if (!"CONFIRMED".equals(booking.getStatus().name())) return;

        var updated = booking.cancelPending();
        bookingPort.save(updated);

        publisher.publishBookingCancelRequested(updated.getId(), updated.getAvailabilityId());
    }

    @Override
    public void applyCancelResult(ApplyBookingCancelResultCommand command) {
        var bookingOpt = bookingPort.findById(command.bookingId());
        if (bookingOpt.isEmpty()) return;

        var booking = bookingOpt.get();

        if ("CANCELLED".equals(command.result())) {
            bookingPort.save(booking.cancelled());
        } else {
            bookingPort.save(booking.fail(command.reason() == null ? "INTERNAL_ERROR" : command.reason()));
        }
    }


}