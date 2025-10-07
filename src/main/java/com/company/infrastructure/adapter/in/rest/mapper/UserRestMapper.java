package com.company.infrastructure.adapter.in.rest.mapper;

import com.company.domain.model.User;
import com.company.infrastructure.adapter.in.rest.dto.RegisterRequestDto;
import com.company.infrastructure.adapter.in.rest.dto.UserResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * CAPA DE INFRAESTRUCTURA - Mapper REST
 * Convierte entre DTOs de la API REST y el modelo de dominio
 * MapStruct genera automáticamente la implementación
 */
@Mapper(componentModel = "spring")
public interface UserRestMapper {

    /**
     * Convierte RegisterRequestDto a User del dominio
     * Ignora campos que se establecen automáticamente
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "profilePictureUrl", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "emailVerified", ignore = true)
    @Mapping(target = "lastLogin", ignore = true)
    @Mapping(target = "lastPasswordChange", ignore = true)
    @Mapping(target = "failedLoginAttempts", ignore = true)
    @Mapping(target = "accountLockedUntil", ignore = true)
    @Mapping(target = "twoFactorEnabled", ignore = true)
    @Mapping(target = "language", ignore = true)
    @Mapping(target = "timezone", ignore = true)
    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "managerId", ignore = true)
    @Mapping(target = "termsAccepted", ignore = true)
    @Mapping(target = "termsAcceptedDate", ignore = true)
    @Mapping(target = "privacyPolicyAccepted", ignore = true)
    @Mapping(target = "marketingEmailsEnabled", ignore = true)
    @Mapping(target = "notes", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    User toDomain(RegisterRequestDto dto);

    /**
     * Convierte User del dominio a UserResponseDto
     * Automáticamente mapea los campos con nombres coincidentes
     */
    UserResponseDto toResponse(User user);
}