package com.bookingservice.application.port.in;

import java.util.UUID;

public interface CancelBookingUseCase {
    void cancel(UUID bookingId);
}