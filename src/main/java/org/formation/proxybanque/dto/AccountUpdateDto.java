package org.formation.proxybanque.dto;

import jakarta.validation.constraints.PositiveOrZero;

import java.util.Date;

public record AccountUpdateDto(

        String accountNumber,

        @PositiveOrZero(message = "Balance cannot be negative")
        Float balance,

        Date openedAt

) {}
