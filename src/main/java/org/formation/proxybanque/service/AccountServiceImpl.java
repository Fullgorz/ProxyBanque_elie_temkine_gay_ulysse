package org.formation.proxybanque.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.formation.proxybanque.dto.AccountCreateDto;
import org.formation.proxybanque.dto.AccountDto;
import org.formation.proxybanque.dto.AccountUpdateDto;
import org.formation.proxybanque.entity.Account;
import org.formation.proxybanque.entity.Client;
import org.formation.proxybanque.mapper.AccountMapper;
import org.formation.proxybanque.repository.AccountRepository;
import org.formation.proxybanque.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService{

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final ClientRepository clientRepository;

    @Override
    public Optional<AccountDto> oneAccount(Long id) {
        return accountRepository.findById(id).map(accountMapper::toDto);
    }

    @Override
    @Transactional
    public AccountDto create(AccountCreateDto dto) {
        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new EntityNotFoundException("Client not found with id: " + dto.clientId()));

        Account entity = accountMapper.toEntity(dto);
        Account saved = accountRepository.save(entity);

        client.getAccounts().add(saved);

        return accountMapper.toDto(saved);
    }

    @Override
    @Transactional
    public Optional<AccountDto> update(Long id, AccountUpdateDto dto) {
        return accountRepository.findById(id).map(
                existing -> {
                    accountMapper.updateEntity(existing, dto);
                    return accountMapper.toDto(existing);
                }
        );
    }

    @Override
    public void delete(Long id) {
        accountRepository.deleteById(id);
    }
}
