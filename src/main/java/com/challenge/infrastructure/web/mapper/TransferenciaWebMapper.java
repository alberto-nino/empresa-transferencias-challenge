package com.challenge.infrastructure.web.mapper;

import com.challenge.domain.model.Transferencia;
import com.challenge.infrastructure.web.dto.request.TransferenciaRequest;
import com.challenge.infrastructure.web.dto.response.TransferenciaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Mapper para convertir entre DTOs web y objetos de dominio de Transferencia
 */
@Mapper(componentModel = "spring")
public interface TransferenciaWebMapper {

    TransferenciaWebMapper INSTANCE = Mappers.getMapper(TransferenciaWebMapper.class);

    /**
     * Convierte request a objeto de dominio
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaTransferencia", ignore = true)
    @Mapping(target = "empresa", ignore = true)
    Transferencia requestToDomain(TransferenciaRequest request);

    /**
     * Convierte objeto de dominio a response
     */
    TransferenciaResponse domainToResponse(Transferencia transferencia);

    /**
     * Convierte lista de objetos de dominio a lista de response
     */
    List<TransferenciaResponse> domainListToResponseList(List<Transferencia> transferencias);
}