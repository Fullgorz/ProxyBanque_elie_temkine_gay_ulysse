package org.formation.proxybanque.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.formation.proxybanque.dto.*;
import org.formation.proxybanque.entity.Advisor;
import org.formation.proxybanque.entity.Client;
import org.formation.proxybanque.mapper.ClientMapper;
import org.formation.proxybanque.repository.AdvisorRepository;
import org.formation.proxybanque.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService{

    private final AdvisorRepository advisorRepository;
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public Optional<ClientDto> oneClient(Long id) {
        return clientRepository.findById(id).map(clientMapper::toDto);
    }

    @Override
    @Transactional
    public ClientDto create(ClientCreateDto dto) {
        Advisor advisor = advisorRepository.findById(dto.advisorId())
                .orElseThrow(() -> new EntityNotFoundException("Advisor not found with id: " + dto.advisorId()));

        Client entity = clientMapper.toEntity(dto);
        Client saved = clientRepository.save(entity);

        advisor.getClients().add(saved);

        return clientMapper.toDto(saved);
    }

    @Override
    @Transactional
    public Optional<ClientDto> update(Long id, ClientUpdateDto dto) {
        return clientRepository.findById(id).map(
                existing -> {
                    clientMapper.updateEntity(existing, dto);
                    return clientMapper.toDto(existing);
                }
        );
    }

    @Override
    public void delete(Long id) {
        clientRepository.deleteById(id);
    }
}
