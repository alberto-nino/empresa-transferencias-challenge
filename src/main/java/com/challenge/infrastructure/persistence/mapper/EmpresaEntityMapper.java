package com.challenge.infrastructure.persistence.mapper;

import com.challenge.domain.model.Empresa;
import com.challenge.infrastructure.persistence.entity.EmpresaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Mapper para convertir entre entidades JPA y objetos de dominio de Empresa
 */
@Mapper(componentModel = "spring", uses = {TransferenciaEntityMapper.class})
public interface EmpresaEntityMapper {

    EmpresaEntityMapper INSTANCE = Mappers.getMapper(EmpresaEntityMapper.class);

    @Mapping(target = "transferencias", ignore = true)
    Empresa toDomain(EmpresaEntity entity);

    @Mapping(target = "transferencias", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    EmpresaEntity toEntity(Empresa domain);

    List<Empresa> toDomainList(List<EmpresaEntity> entities);

    List<EmpresaEntity> toEntityList(List<Empresa> domains);
}