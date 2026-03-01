package com.bookingservice.infrastructure.adapter.out.messaging;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitBookingConfig {

    public static final String EXCHANGE = "booking.exchange";

    public static final String BOOKING_REQUESTED_QUEUE = "booking.requested.queue";
    public static final String BOOKING_REQUESTED_KEY = "booking.requested";

    public static final String BOOKING_CANCEL_RESULT_QUEUE = "booking.cancel.result.queue";
    public static final String BOOKING_CANCEL_RESULT_KEY = "booking.cancel.result";

    @Bean
    public TopicExchange bookingExchange() {
        return new TopicExchange(EXCHANGE, true, false);
    }

    @Bean
    public Queue bookingRequestedQueue() {
        return QueueBuilder.durable(BOOKING_REQUESTED_QUEUE).build();
    }

    @Bean
    public Binding bookingRequestedBinding(TopicExchange bookingExchange, Queue bookingRequestedQueue) {
        return BindingBuilder.bind(bookingRequestedQueue)
                .to(bookingExchange)
                .with(BOOKING_REQUESTED_KEY);
    }

    @Bean
    public Queue bookingCancelResultQueue() {
        return QueueBuilder.durable(BOOKING_CANCEL_RESULT_QUEUE).build();
    }

    @Bean
    public Binding bookingCancelResultBinding(TopicExchange bookingExchange, Queue bookingCancelResultQueue) {
        return BindingBuilder.bind(bookingCancelResultQueue)
                .to(bookingExchange)
                .with(BOOKING_CANCEL_RESULT_KEY);
    }

}