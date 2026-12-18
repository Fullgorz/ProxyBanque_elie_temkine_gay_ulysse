package org.formation.proxybanque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.proxybanque.dto.AccountCreateDto;
import org.formation.proxybanque.dto.AccountDto;
import org.formation.proxybanque.dto.AccountTransferDto;
import org.formation.proxybanque.dto.AccountUpdateDto;
import org.formation.proxybanque.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping()
    AccountDto create(@RequestBody @Valid AccountCreateDto dto) {
        return service.create(dto);
    }

    @PostMapping("/transfer")
    AccountDto transfer(@RequestBody @Valid AccountTransferDto dto) {
        return service.transfer(dto);
    }

    @GetMapping("{id}")
    ResponseEntity<AccountDto> account(@PathVariable Long id) {
        return service.oneAccount(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    ResponseEntity<AccountDto> update(@PathVariable Long id, @RequestBody @Valid AccountUpdateDto dto) {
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

