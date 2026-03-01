package com.bookingservice.application.port.in;

import com.bookingservice.domain.model.Booking;

public interface CreateBookingUseCase {
    Booking create(CreateBookingCommand command);
}