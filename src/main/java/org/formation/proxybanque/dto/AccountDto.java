package org.formation.proxybanque.dto;

import java.util.Date;

public record AccountDto(
        Long id,
        String accountNumber,
        Float balance,
        Date openedAt
) {}
