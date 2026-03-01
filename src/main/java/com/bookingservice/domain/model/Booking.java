package com.bookingservice.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class Booking {

    public enum Status { PENDING, CONFIRMED, REJECTED, FAILED, CANCEL_PENDING, CANCELLED }

    private final UUID id;
    private final UUID availabilityId;
    private final String note;
    private final String detail; // per ora string (JSON). Poi lo mettiamo JSONB in persistence.
    private final Status status;
    private final String reason;
    private final Instant createdAt;
    private final Instant updatedAt;


    private Booking(UUID id,
                    UUID availabilityId,
                    String note,
                    String detail,
                    Status status,
                    String reason,
                    Instant createdAt,
                    Instant updatedAt) {
        this.id = id;
        this.availabilityId = availabilityId;
        this.note = note;
        this.detail = detail;
        this.status = status;
        this.reason = reason;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Booking createPending(UUID availabilityId, String note) {
        if (availabilityId == null) throw new IllegalArgumentException("availabilityId is required");
        Instant now = Instant.now();
        return new Booking(UUID.randomUUID(), availabilityId, note, null, Status.PENDING, null, now, now);
    }

    public static Booking restore(UUID id,
                                  UUID availabilityId,
                                  String note,
                                  String detail,
                                  Status status,
                                  String reason,
                                  Instant createdAt,
                                  Instant updatedAt) {
        return new Booking(id, availabilityId, note, detail, status, reason, createdAt, updatedAt);
    }

    public Booking confirm(String detailJson) {
        Instant now = Instant.now();
        return new Booking(this.id, this.availabilityId, this.note, detailJson, Status.CONFIRMED, null, this.createdAt, now);
    }

    public Booking reject(String reason) {
        Instant now = Instant.now();
        return new Booking(this.id, this.availabilityId, this.note, null, Status.REJECTED, reason, this.createdAt, now);
    }

    public Booking fail(String reason) {
        Instant now = Instant.now();
        return new Booking(this.id, this.availabilityId, this.note, null, Status.FAILED, reason, this.createdAt, now);
    }

    public Booking cancelPending() {
        Instant now = Instant.now();
        return new Booking(this.id, this.availabilityId, this.note, this.detail, Status.CANCEL_PENDING, null, this.createdAt, now);
    }

    public Booking cancelled() {
        Instant now = Instant.now();
        return new Booking(this.id, this.availabilityId, this.note, this.detail, Status.CANCELLED, null, this.createdAt, now);
    }


}