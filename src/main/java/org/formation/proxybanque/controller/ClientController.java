package org.formation.proxybanque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.proxybanque.dto.ClientCreateDto;
import org.formation.proxybanque.dto.ClientDto;
import org.formation.proxybanque.dto.ClientUpdateDto;
import org.formation.proxybanque.service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService service;

    @PostMapping
    ClientDto create(@RequestBody @Valid ClientCreateDto dto) {
        return service.create(dto);
    }

    @GetMapping("{id}")
    ResponseEntity<ClientDto> client(@PathVariable Long id) {
        return service.oneClient(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    ResponseEntity<ClientDto> update(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto dto) {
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

