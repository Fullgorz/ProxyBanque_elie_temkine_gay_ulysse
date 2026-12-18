package org.formation.proxybanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.Date;

public record AccountCreateDto(
        @NotNull(message = "Opening an account requires a client id")
        Long clientId,

        @NotBlank(message = "Opening an account requires an account number")
        String accountNumber,

        @PositiveOrZero(message = "Balance cannot be negative")
        Float balance,

        Date openedAt

) {}
