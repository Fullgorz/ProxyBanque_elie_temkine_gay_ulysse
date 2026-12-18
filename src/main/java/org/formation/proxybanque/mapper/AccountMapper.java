package org.formation.proxybanque.mapper;

import org.formation.proxybanque.dto.AccountCreateDto;
import org.formation.proxybanque.dto.AccountDto;
import org.formation.proxybanque.dto.AccountUpdateDto;
import org.formation.proxybanque.entity.Account;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface AccountMapper {

    AccountDto toDto(Account account);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "clientId", ignore = true)
    Account toEntity(AccountCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateEntity(@MappingTarget Account entity, AccountUpdateDto dto);
}
