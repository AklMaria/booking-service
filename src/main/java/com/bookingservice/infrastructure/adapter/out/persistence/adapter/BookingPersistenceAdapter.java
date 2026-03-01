package com.bookingservice.infrastructure.adapter.out.persistence.adapter;

import com.bookingservice.application.port.out.BookingPort;
import com.bookingservice.domain.model.Booking;
import com.bookingservice.infrastructure.adapter.out.persistence.mapper.BookingPersistenceMapper;
import com.bookingservice.infrastructure.adapter.out.persistence.repository.BookingJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class BookingPersistenceAdapter implements BookingPort {

    private final BookingJpaRepository repo;
    private final BookingPersistenceMapper mapper;

    public BookingPersistenceAdapter(BookingJpaRepository repo, BookingPersistenceMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public Booking save(Booking booking) {
        var saved = repo.save(mapper.toEntity(booking));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Booking> findById(UUID id) {
        return repo.findById(id).map(mapper::toDomain);
    }
    @Override
    public List<Booking> findAll() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }
    @Override
    public List<Booking> findByStatus(String status) {
        return repo.findByStatus(status).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Booking> findByAvailabilityId(UUID availabilityId) {
        return repo.findByAvailabilityId(availabilityId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Booking> findByAvailabilityIdAndStatus(UUID availabilityId, String status) {
        return repo.findByAvailabilityIdAndStatus(availabilityId, status).stream().map(mapper::toDomain).toList();
    }
}