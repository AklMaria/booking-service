package com.bookingservice.infrastructure.adapter.out.persistence.mapper;

import com.bookingservice.domain.model.Booking;
import com.bookingservice.infrastructure.adapter.out.persistence.entity.BookingEntity;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Component
public class BookingPersistenceMapper {

    public BookingEntity toEntity(Booking b) {
        BookingEntity e = new BookingEntity();
        e.setId(b.getId());
        e.setAvailabilityId(b.getAvailabilityId());
        e.setNote(b.getNote());
        e.setDetail(b.getDetail());
        e.setStatus(b.getStatus().name());
        e.setReason(b.getReason());
        e.setCreatedAt(OffsetDateTime.ofInstant(b.getCreatedAt(), ZoneOffset.UTC));
        e.setUpdatedAt(OffsetDateTime.ofInstant(b.getUpdatedAt(), ZoneOffset.UTC));
        return e;
    }

    public Booking toDomain(BookingEntity e) {
        return Booking.restore(
                e.getId(),
                e.getAvailabilityId(),
                e.getNote(),
                e.getDetail(),
                Booking.Status.valueOf(e.getStatus()),
                e.getReason(),
                e.getCreatedAt().toInstant(),
                e.getUpdatedAt().toInstant()
        );
    }
}