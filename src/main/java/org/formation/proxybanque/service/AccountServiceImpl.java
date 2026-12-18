package org.formation.proxybanque.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.formation.proxybanque.dto.AccountCreateDto;
import org.formation.proxybanque.dto.AccountDto;
import org.formation.proxybanque.dto.AccountTransferDto;
import org.formation.proxybanque.dto.AccountUpdateDto;
import org.formation.proxybanque.entity.Account;
import org.formation.proxybanque.entity.Client;
import org.formation.proxybanque.mapper.AccountMapper;
import org.formation.proxybanque.repository.AccountRepository;
import org.formation.proxybanque.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;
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
    public AccountDto transfer(AccountTransferDto dto) {

        if (Objects.equals(dto.senderId(), dto.receiverId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Receiver and sender cannot be the same account"
            );
        }

        Account sender = accountRepository.findById(dto.senderId())
                .orElseThrow(() -> new EntityNotFoundException("Sender account not found"));

        Account receiver = accountRepository.findById(dto.receiverId())
                .orElseThrow(() -> new EntityNotFoundException("Receiver account not found"));

        Float amount = dto.amount();

        if (sender.getBalance() < amount) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient balance"
            );
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepository.save(sender);
        accountRepository.save(receiver);

        return accountMapper.toDto(sender);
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
