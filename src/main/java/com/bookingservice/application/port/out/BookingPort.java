package com.bookingservice.application.port.out;

import com.bookingservice.domain.model.Booking;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

public interface BookingPort {
    Booking save(Booking booking);
    Optional<Booking> findById(UUID id);
    List<Booking> findAll();
    List<Booking> findByStatus(String status);
    List<Booking> findByAvailabilityId(UUID availabilityId);
    List<Booking> findByAvailabilityIdAndStatus(UUID availabilityId, String status);
}