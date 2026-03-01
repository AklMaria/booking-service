package com.bookingservice.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateBookingRequest {

    @NotNull
    private UUID availabilityId;

    private String note;


}