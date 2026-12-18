package org.formation.proxybanque.dto;

public record ClientDto(
        Long id,
        String firstname,
        String lastname,
        List<AccountDto> accounts,
        String address,
        String postcode,
        String city,
        String phone
) {}
