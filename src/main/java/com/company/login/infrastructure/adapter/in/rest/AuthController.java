package com.company.login.infrastructure.adapter.in.rest;

import com.company.login.service.JwtService;
import com.company.login.domain.model.User;
import com.company.login.domain.port.in.AuthServicePort;
import com.company.login.infrastructure.adapter.in.rest.dto.AuthResponseDto;
import com.company.login.infrastructure.adapter.in.rest.dto.LoginRequestDto;
import com.company.login.infrastructure.adapter.in.rest.dto.RegisterRequestDto;
import com.company.login.infrastructure.adapter.in.rest.dto.UserResponseDto;
import com.company.login.infrastructure.adapter.in.rest.mapper.UserRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * CAPA DE INFRAESTRUCTURA - Controlador REST (Adaptador de Entrada)
 * Expone los endpoints HTTP para autenticación y registro
 * Este es el punto de entrada de las peticiones HTTP
 */
@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "Endpoints de autenticación y registro")
public class AuthController {

    private final AuthServicePort authService;
    private final UserRestMapper userRestMapper;
    private final JwtService jwtService;

    /**
     * Endpoint para registrar un nuevo usuario
     * POST /api/v1/auth/register
     */
    @PostMapping("/register")
    @Operation(summary = "Registrar nuevo usuario",
            description = "Crea una nueva cuenta de usuario en el sistema")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody RegisterRequestDto request) {
        log.info("Register request received for username: {}", request.getUsername());

        // Convertir DTO a modelo de dominio
        User user = userRestMapper.toDomain(request);

        // Ejecutar caso de uso de registro
        User registeredUser = authService.register(user);

        // Convertir modelo de dominio a DTO de respuesta
        UserResponseDto response = userRestMapper.toResponse(registeredUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Endpoint para iniciar sesión
     * POST /api/v1/auth/login
     */
    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión",
            description = "Autentica un usuario y retorna un token JWT")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginRequestDto request) {
        log.info("Login request received for username: {}", request.getUsername());

        // Ejecutar caso de uso de login
        String token = authService.login(request.getUsername(), request.getPassword());

        // Obtener datos del usuario autenticado
        User user = authService.getUserByUsername(request.getUsername());
        UserResponseDto userResponse = userRestMapper.toResponse(user);

        // Construir respuesta con token
        AuthResponseDto response = AuthResponseDto.builder()
                .token(token)
                .type("Bearer")
                .user(userResponse)
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * Endpoint para obtener información del usuario actual
     * GET /api/v1/auth/me
     * Requiere autenticación JWT
     */
    @GetMapping("/me")
    @Operation(summary = "Obtener usuario actual",
            description = "Retorna la información del usuario autenticado")
    public ResponseEntity<UserResponseDto> getCurrentUser(Authentication authentication) {
        log.info("Get current user request");

        // Obtener usuario del contexto de seguridad
        User currentUser = (User) authentication.getPrincipal();

        // Obtener datos actualizados del usuario
        User user = authService.getUserById(currentUser.getId());
        UserResponseDto response = userRestMapper.toResponse(user);

        return ResponseEntity.ok(response);
    }
}