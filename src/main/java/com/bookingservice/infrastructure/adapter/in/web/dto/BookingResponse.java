package com.bookingservice.infrastructure.adapter.in.web.dto;

import java.util.UUID;

public record BookingResponse(
        UUID id,
        UUID availabilityId,
        String status,
        String reason,
        String detail
) {}