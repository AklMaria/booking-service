package com.bookingservice.application.port.in;

import java.util.UUID;

public record CreateBookingCommand(UUID availabilityId, String note) {}