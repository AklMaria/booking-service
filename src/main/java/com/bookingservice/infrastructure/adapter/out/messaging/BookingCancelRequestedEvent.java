package com.bookingservice.infrastructure.adapter.out.messaging;

import java.time.Instant;
import java.util.UUID;

public record BookingCancelRequestedEvent(
        UUID bookingId,
        UUID availabilityId,
        Instant timestamp
) {}