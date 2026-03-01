package com.bookingservice.application.port.in;

import java.util.UUID;

public record ApplyBookingCancelResultCommand(
        UUID bookingId,
        String result,
        String reason
) {}