package com.bookingservice.infrastructure.adapter.in.messaging;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitBookingConsumerConfig {

    public static final String EXCHANGE = "booking.exchange";

    //Per creare
    public static final String BOOKING_RESULT_QUEUE = "booking.result.queue";
    public static final String BOOKING_RESULT_KEY = "booking.result";

    //Per cancellare
    public static final String BOOKING_CANCEL_REQUESTED_QUEUE = "booking.cancel.requested.queue";
    public static final String BOOKING_CANCEL_REQUESTED_KEY = "booking.cancel.requested";

    @Bean
    public Queue bookingResultQueue() {
        return QueueBuilder.durable(BOOKING_RESULT_QUEUE).build();
    }

    @Bean
    public Binding bookingResultBinding(TopicExchange bookingExchange, Queue bookingResultQueue) {
        return BindingBuilder.bind(bookingResultQueue).to(bookingExchange).with(BOOKING_RESULT_KEY);
    }

    @Bean
    public Queue bookingCancelRequestedQueue() {
        return QueueBuilder.durable(BOOKING_CANCEL_REQUESTED_QUEUE).build();
    }

    @Bean
    public Binding bookingCancelRequestedBinding(TopicExchange bookingExchange, Queue bookingCancelRequestedQueue) {
        return BindingBuilder.bind(bookingCancelRequestedQueue)
                .to(bookingExchange)
                .with(BOOKING_CANCEL_REQUESTED_KEY);
    }
}