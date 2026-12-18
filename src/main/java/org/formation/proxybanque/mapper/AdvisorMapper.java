package org.formation.proxybanque.mapper;

import org.formation.proxybanque.dto.AdvisorCreateDto;
import org.formation.proxybanque.dto.AdvisorDto;
import org.formation.proxybanque.dto.AdvisorUpdateDto;
import org.formation.proxybanque.entity.Advisor;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface AdvisorMapper {

    AdvisorDto toDto(Advisor advisor);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "clients", ignore = true)
    Advisor toEntity(AdvisorCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "clients", ignore = true)
    void updateEntity(@MappingTarget Advisor entity, AdvisorUpdateDto dto);
}
