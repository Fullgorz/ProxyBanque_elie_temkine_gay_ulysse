package org.formation.proxybanque.service;

import org.formation.proxybanque.dto.AccountCreateDto;
import org.formation.proxybanque.dto.AccountDto;
import org.formation.proxybanque.dto.AccountTransferDto;
import org.formation.proxybanque.dto.AccountUpdateDto;

import java.util.Optional;

public interface AccountService {
    Optional<AccountDto> oneAccount(Long id);
    AccountDto create(AccountCreateDto dto);
    AccountDto transfer(AccountTransferDto dto);
    Optional<AccountDto> update(Long id, AccountUpdateDto dto);
    void delete(Long id);
}
