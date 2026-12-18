package org.formation.proxybanque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.proxybanque.dto.AdvisorCreateDto;
import org.formation.proxybanque.dto.AdvisorDto;
import org.formation.proxybanque.dto.AdvisorUpdateDto;
import org.formation.proxybanque.service.AdvisorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("advisors")
@RequiredArgsConstructor
public class AdvisorController {

    private final AdvisorService service;

    @PostMapping()
    AdvisorDto create(@RequestBody @Valid AdvisorCreateDto dto) {
        return service.create(dto);
    }

    @GetMapping("{id}")
    ResponseEntity<AdvisorDto> advisor(@PathVariable Long id) {
        return service.oneAdvisor(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    ResponseEntity<AdvisorDto> update(@PathVariable Long id, @RequestBody @Valid AdvisorUpdateDto dto) {
        return service.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}

