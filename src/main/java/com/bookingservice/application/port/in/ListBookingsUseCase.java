package com.bookingservice.application.port.in;

import com.bookingservice.domain.model.Booking;
import java.util.List;

public interface ListBookingsUseCase {
    List<Booking> listAll();
}