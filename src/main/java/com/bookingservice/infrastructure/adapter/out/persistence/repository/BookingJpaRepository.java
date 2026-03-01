package com.bookingservice.infrastructure.adapter.out.persistence.repository;

import com.bookingservice.infrastructure.adapter.out.persistence.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;
import java.util.UUID;

public interface BookingJpaRepository extends JpaRepository<BookingEntity, UUID> {
    List<BookingEntity> findByStatus(String status);
    List<BookingEntity> findByAvailabilityId(UUID availabilityId);
    List<BookingEntity> findByAvailabilityIdAndStatus(UUID availabilityId, String status);
}