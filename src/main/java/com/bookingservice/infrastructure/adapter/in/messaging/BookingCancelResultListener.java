package com.bookingservice.infrastructure.adapter.in.messaging;

import com.bookingservice.application.port.in.ApplyBookingCancelResultCommand;
import com.bookingservice.application.port.in.ApplyBookingCancelResultUseCase;
import com.bookingservice.infrastructure.adapter.in.messaging.dto.BookingCancelResultEvent;
import com.bookingservice.infrastructure.adapter.out.messaging.RabbitBookingConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class BookingCancelResultListener {

    private final ObjectMapper objectMapper;
    private final ApplyBookingCancelResultUseCase useCase;

    public BookingCancelResultListener(ObjectMapper objectMapper, ApplyBookingCancelResultUseCase useCase) {
        this.objectMapper = objectMapper;
        this.useCase = useCase;
    }

    @RabbitListener(queues = RabbitBookingConfig.BOOKING_CANCEL_RESULT_QUEUE)
    public void onMessage(String json) {
        try {
            BookingCancelResultEvent event = objectMapper.readValue(json, BookingCancelResultEvent.class);
            useCase.applyCancelResult(new ApplyBookingCancelResultCommand(
                    event.bookingId(),
                    event.result(),
                    event.reason()
            ));
        } catch (Exception ignored) {
        }
    }
}