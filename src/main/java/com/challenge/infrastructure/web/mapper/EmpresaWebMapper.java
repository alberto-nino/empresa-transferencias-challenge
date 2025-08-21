package com.challenge.infrastructure.web.mapper;

import com.challenge.domain.model.Empresa;
import com.challenge.infrastructure.web.dto.request.EmpresaAdhesionRequest;
import com.challenge.infrastructure.web.dto.response.EmpresaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Mapper para convertir entre DTOs web y objetos de dominio de Empresa
 */
@Mapper(componentModel = "spring")
public interface EmpresaWebMapper {

    EmpresaWebMapper INSTANCE = Mappers.getMapper(EmpresaWebMapper.class);

    /**
     * Convierte request de adhesion a objeto de dominio
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaAdhesion", ignore = true)
    @Mapping(target = "transferencias", ignore = true)
    Empresa requestToDomain(EmpresaAdhesionRequest request);

    /**
     * Convierte objeto de dominio a response
     */
    EmpresaResponse domainToResponse(Empresa empresa);

    /**
     * Convierte lista de objetos de dominio a lista de response
     */
    List<EmpresaResponse> domainListToResponseList(List<Empresa> empresas);
}