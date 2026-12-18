package org.formation.proxybanque.dto;

import java.util.ArrayList;

public record ClientDto(
        Long id,
        String firstname,
        String lastname,
        //ArrayList<AccountDto> accounts,
        String address,
        String postcode,
        String city,
        String phone
) {}
