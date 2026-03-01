package com.bookingservice.application.port.out;

import java.util.UUID;

public interface BookingEventPublisherPort {
    void publishBookingRequested(UUID bookingId, UUID availabilityId, String note);
    void publishBookingCancelRequested(UUID bookingId, UUID availabilityId);
}