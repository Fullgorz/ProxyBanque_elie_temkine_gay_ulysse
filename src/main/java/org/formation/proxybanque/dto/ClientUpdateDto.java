package org.formation.proxybanque.dto;

import jakarta.validation.constraints.NotBlank;

public record ClientUpdateDto(
        @NotBlank(message = "Client needs to have a firstname")
        String firstname,
        @NotBlank(message = "Client needs to have a lastname")
        String lastname,
        String address,
        String postcode,
        String city,
        String phone
) {}
