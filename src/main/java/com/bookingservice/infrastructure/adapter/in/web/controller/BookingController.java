package com.bookingservice.infrastructure.adapter.in.web.controller;

import com.bookingservice.application.port.in.*;
import com.bookingservice.infrastructure.adapter.in.web.dto.BookingResponse;
import com.bookingservice.infrastructure.adapter.in.web.dto.CreateBookingRequest;
import com.bookingservice.infrastructure.adapter.in.web.mapper.BookingWebMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Optional;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final CreateBookingUseCase createBooking;
    private final BookingWebMapper mapper;
    private final GetBookingUseCase getBooking;
    private final ListBookingsUseCase listBookings;
    private final SearchBookingsUseCase searchBookings;
    private final CancelBookingUseCase cancelBooking;

    public BookingController(CreateBookingUseCase createBooking, GetBookingUseCase getBooking, BookingWebMapper mapper, ListBookingsUseCase listBookings, SearchBookingsUseCase searchBookings, CancelBookingUseCase cancelBooking) {
        this.createBooking = createBooking;
        this.getBooking = getBooking;
        this.listBookings = listBookings;
        this.mapper = mapper;
        this.searchBookings = searchBookings;
        this.cancelBooking = cancelBooking;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(@Valid @RequestBody CreateBookingRequest request) {
        var created = createBooking.create(mapper.toCommand(request));
        // asincrono: ritorniamo 202 (PENDING)
        return ResponseEntity.accepted().body(mapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getById(@PathVariable UUID id) {
        return getBooking.getById(id)
                .map(b -> ResponseEntity.ok(mapper.toResponse(b)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> list(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) UUID availabilityId
    ) {
        var list = searchBookings.search(
                Optional.ofNullable(status),
                Optional.ofNullable(availabilityId)
        ).stream().map(mapper::toResponse).toList();

        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable UUID id) {
        cancelBooking.cancel(id);
        return ResponseEntity.accepted().build();
    }
}