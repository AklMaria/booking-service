package com.bookingservice.application.port.in;

import com.bookingservice.domain.model.Booking;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SearchBookingsUseCase {
    List<Booking> search(Optional<String> status, Optional<UUID> availabilityId);
}