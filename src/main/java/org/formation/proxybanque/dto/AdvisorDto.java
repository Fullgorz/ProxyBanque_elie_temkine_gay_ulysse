package org.formation.proxybanque.dto;

import org.formation.proxybanque.entity.Client;

import java.util.List;

public record AdvisorDto(
        Long id,
        List<Client> clients
) {}
