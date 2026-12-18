package org.formation.proxybanque.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AccountTransferDto(

        @NotNull(message = "Transferring money requires a sender")
        Long senderId,

        @NotNull(message = "Transferring money requires a receiver")
        Long receiverId,

        @NotNull(message = "Transfer amount is required")
        @Positive(message = "Transfer amount must be greater than zero")
        Float amount
) {}
