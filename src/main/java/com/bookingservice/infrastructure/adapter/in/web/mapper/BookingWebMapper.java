package com.bookingservice.infrastructure.adapter.in.web.mapper;

import com.bookingservice.application.port.in.CreateBookingCommand;
import com.bookingservice.domain.model.Booking;
import com.bookingservice.infrastructure.adapter.in.web.dto.BookingResponse;
import com.bookingservice.infrastructure.adapter.in.web.dto.CreateBookingRequest;
import org.springframework.stereotype.Component;

@Component
public class BookingWebMapper {

    public CreateBookingCommand toCommand(CreateBookingRequest req) {
        return new CreateBookingCommand(req.getAvailabilityId(), req.getNote());
    }

    public BookingResponse toResponse(Booking b) {
        return new BookingResponse(
                b.getId(),
                b.getAvailabilityId(),
                b.getStatus().name(),
                b.getReason(),
                b.getDetail()
        );
    }
}