package com.bookingservice.infrastructure.adapter.in.messaging;

import com.bookingservice.application.port.in.ApplyBookingResultCommand;
import com.bookingservice.application.port.in.ApplyBookingResultUseCase;
import com.bookingservice.infrastructure.adapter.in.messaging.dto.BookingResultEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class BookingResultListener {

    private final ObjectMapper objectMapper;
    private final ApplyBookingResultUseCase applyBookingResult;

    public BookingResultListener(ObjectMapper objectMapper, ApplyBookingResultUseCase applyBookingResult) {
        this.objectMapper = objectMapper;
        this.applyBookingResult = applyBookingResult;
    }

    @RabbitListener(queues = RabbitBookingConsumerConfig.BOOKING_RESULT_QUEUE)
    public void onMessage(String json) {
        try {
            BookingResultEvent event = objectMapper.readValue(json, BookingResultEvent.class);

            // dettaglio: salviamo l’intero evento (o solo resource+slot). Qui salviamo tutto il JSON ricevuto.
            String detailJson = null;
            if ("CONFIRMED".equals(event.result())) {
                detailJson = json;
            }

            applyBookingResult.apply(new ApplyBookingResultCommand(
                    event.bookingId(),
                    event.result(),
                    event.reason(),
                    detailJson
            ));
        } catch (Exception e) {
            // se vuoi, logga. Non rilanciamo per non ri-queue infinito
        }
    }
}