package org.formation.proxybanque.dto;

import jakarta.validation.constraints.NotBlank;

public record ClientCreateDto(
        @NotBlank(message = "Client firstname is required")
        String firstname,
        @NotBlank(message = "Client lastname is required")
        String lastname,
        String address,
        String postcode,
        String city,
        String phone
) {}
