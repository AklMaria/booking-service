package com.bookingservice.application.port.in;

import java.util.UUID;

public record ApplyBookingResultCommand(
        UUID bookingId,
        String result,
        String reason,
        String detailJson
) {}