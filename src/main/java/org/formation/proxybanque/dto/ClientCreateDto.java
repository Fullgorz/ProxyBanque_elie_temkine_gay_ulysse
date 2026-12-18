package org.formation.proxybanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClientCreateDto(
        @NotBlank(message = "Client firstname is required")
        String firstname,

        @NotBlank(message = "Client lastname is required")
        String lastname,

        @NotNull(message = "Client must have an Advisor")
        Long advisorId,

        String address,

        String postcode,

        String city,

        String phone
) {}
