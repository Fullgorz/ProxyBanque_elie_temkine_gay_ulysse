package org.formation.proxybanque.service;

import org.formation.proxybanque.dto.AdvisorCreateDto;
import org.formation.proxybanque.dto.AdvisorDto;
import org.formation.proxybanque.dto.AdvisorUpdateDto;

import java.util.Optional;

public interface AdvisorService {
    Optional<AdvisorDto> oneAdvisor(Long id);
    AdvisorDto create(AdvisorCreateDto dto);
    Optional<AdvisorDto> update(Long id, AdvisorUpdateDto dto);
    void delete(Long id);
}
