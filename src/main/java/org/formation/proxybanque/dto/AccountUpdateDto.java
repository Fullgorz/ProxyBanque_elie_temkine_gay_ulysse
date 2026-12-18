package org.formation.proxybanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.Date;

public record AccountUpdateDto(
        @NotBlank(message = "Account number cannot be blank")
        String accountNumber,
        @PositiveOrZero(message = "Balance cannot be negative")
        Float balance,
        Date openedAt
) {}
