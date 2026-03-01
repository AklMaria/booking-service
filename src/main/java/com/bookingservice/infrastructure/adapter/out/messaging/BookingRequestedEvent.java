package com.bookingservice.infrastructure.adapter.out.messaging;

import java.time.Instant;
import java.util.UUID;

public record BookingRequestedEvent(
        UUID bookingId,
        UUID availabilityId,
        String note,
        Instant timestamp
) {}