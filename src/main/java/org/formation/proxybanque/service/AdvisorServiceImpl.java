package org.formation.proxybanque.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.formation.proxybanque.dto.AdvisorCreateDto;
import org.formation.proxybanque.dto.AdvisorDto;
import org.formation.proxybanque.dto.AdvisorUpdateDto;
import org.formation.proxybanque.entity.Advisor;
import org.formation.proxybanque.mapper.AdvisorMapper;
import org.formation.proxybanque.repository.AdvisorRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdvisorServiceImpl implements AdvisorService{

    private final AdvisorRepository advisorRepository;
    private final AdvisorMapper advisorMapper;

    @Override
    public Optional<AdvisorDto> oneAdvisor(Long id) {
        return advisorRepository.findById(id).map(advisorMapper::toDto);
    }

    @Override
    public AdvisorDto create(AdvisorCreateDto dto) {
        Advisor entity = advisorMapper.toEntity(dto);
        Advisor saved = advisorRepository.save(entity);
        return advisorMapper.toDto(saved);
    }

    @Override
    @Transactional
    public Optional<AdvisorDto> update(Long id, AdvisorUpdateDto dto) {
        return advisorRepository.findById(id).map(
                existing -> {
                    advisorMapper.updateEntity(existing, dto);
                    return advisorMapper.toDto(existing);
                }
        );
    }

    @Override
    public void delete(Long id) {
        advisorRepository.deleteById(id);
    }
}
