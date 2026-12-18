package org.formation.proxybanque.dto;

import jakarta.validation.constraints.NotBlank;

public record ClientUpdateDto(

        String firstname,

        String lastname,

        String address,

        String postcode,

        String city,

        String phone
) {}
