package com.company.login.infrastructure.adapter.in.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CAPA DE INFRAESTRUCTURA - DTO de Response para Autenticación
 * Retorna el token JWT junto con los datos del usuario autenticado
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDto {

    private String token;
    private String type; // Ejemplo: "Bearer"
    private UserResponseDto user;
}