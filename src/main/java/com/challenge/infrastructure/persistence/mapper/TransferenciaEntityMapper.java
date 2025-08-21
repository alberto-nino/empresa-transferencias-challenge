package com.challenge.infrastructure.persistence.mapper;

import com.challenge.domain.model.Transferencia;
import com.challenge.infrastructure.persistence.entity.TransferenciaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Mapper para convertir entre entidades JPA y objetos de dominio de Transferencia
 */
@Mapper(componentModel = "spring")
public interface TransferenciaEntityMapper {

    TransferenciaEntityMapper INSTANCE = Mappers.getMapper(TransferenciaEntityMapper.class);

    @Mapping(target = "empresa", ignore = true)
    Transferencia toDomain(TransferenciaEntity entity);


    @Mapping(target = "empresa", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    TransferenciaEntity toEntity(Transferencia domain);

    List<Transferencia> toDomainList(List<TransferenciaEntity> entities);

    List<TransferenciaEntity> toEntityList(List<Transferencia> domains);
}