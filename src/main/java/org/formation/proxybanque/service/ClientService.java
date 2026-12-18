package org.formation.proxybanque.service;

import org.formation.proxybanque.dto.ClientCreateDto;
import org.formation.proxybanque.dto.ClientDto;
import org.formation.proxybanque.dto.ClientUpdateDto;

import java.util.Optional;

public interface ClientService {
    Optional<ClientDto> oneClient(Long id);
    ClientDto create(ClientCreateDto dto);
    Optional<ClientDto> update(Long id, ClientUpdateDto dto);
    void delete(Long id);
}
