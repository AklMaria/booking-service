package com.bookingservice.infrastructure.adapter.in.messaging.dto;

import java.time.Instant;
import java.util.UUID;

public record BookingCancelResultEvent(
        UUID bookingId,
        UUID availabilityId,
        String result,   // CANCELLED | FAILED
        String reason,   // NOTHING_TO_RELEASE | INTERNAL_ERROR
        Instant timestamp
) {}