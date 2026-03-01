package com.bookingservice.infrastructure.adapter.out.messaging;

import com.bookingservice.application.port.out.BookingEventPublisherPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class RabbitBookingEventPublisher implements BookingEventPublisherPort {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public RabbitBookingEventPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void publishBookingRequested(UUID bookingId, UUID availabilityId, String note) {
        try {
            BookingRequestedEvent event = new BookingRequestedEvent(
                    bookingId,
                    availabilityId,
                    note,
                    Instant.now()
            );

            String json = objectMapper.writeValueAsString(event);

            rabbitTemplate.convertAndSend(
                    RabbitBookingConfig.EXCHANGE,
                    RabbitBookingConfig.BOOKING_REQUESTED_KEY,
                    json
            );
        } catch (Exception e) {
            throw new IllegalStateException("Failed to publish BookingRequestedEvent", e);
        }
    }
    @Override
    public void publishBookingCancelRequested(UUID bookingId, UUID availabilityId) {
        try {
            BookingCancelRequestedEvent event = new BookingCancelRequestedEvent(bookingId, availabilityId, Instant.now());
            String json = objectMapper.writeValueAsString(event);

            rabbitTemplate.convertAndSend(
                    RabbitBookingConfig.EXCHANGE,
                    "booking.cancel.requested",
                    json
            );
        } catch (Exception e) {
            throw new IllegalStateException("Failed to publish BookingCancelRequestedEvent", e);
        }
    }
}