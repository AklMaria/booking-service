package com.bookingservice;

import org.junit.jupiter.api.Disabled;
import org.springframework.boot.test.context.SpringBootTest;

@Disabled("Disabled to avoid requiring external services (DB/RabbitMQ) during build")
@SpringBootTest
class BookingServiceApplicationTests {
}