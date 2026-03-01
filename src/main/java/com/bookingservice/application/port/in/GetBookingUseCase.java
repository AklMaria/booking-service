package com.bookingservice.application.port.in;

import com.bookingservice.domain.model.Booking;
import java.util.Optional;
import java.util.UUID;

public interface GetBookingUseCase {
    Optional<Booking> getById(UUID id);
}