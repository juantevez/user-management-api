package com.company.login.infrastructure.security;

import com.company.login.service.JwtService;
import com.company.login.domain.port.out.UserPort;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * CAPA DE INFRAESTRUCTURA - Filtro de Autenticación JWT
 * Intercepta cada request HTTP, valida el token JWT y establece el contexto de seguridad
 * Extiende OncePerRequestFilter para garantizar una única ejecución por request
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserPort userPort;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        // Obtener el header Authorization
        final String authHeader = request.getHeader("Authorization");

        // Si no hay header o no comienza con "Bearer ", continuar sin autenticar
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            // Extraer el token JWT (después de "Bearer ")
            final String jwt = authHeader.substring(7);
            final String username = jwtService.extractUsername(jwt);

            // Si hay username y no hay autenticación en el contexto
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                var userOptional = userPort.findByUsername(username);

                if (userOptional.isPresent()) {
                    var user = userOptional.get();

                    // Validar el token
                    if (jwtService.validateToken(jwt, username)) {
                        // Crear las authorities basadas en el rol del usuario
                        List<SimpleGrantedAuthority> authorities =
                                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));

                        // Crear el token de autenticación
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        user,      // Principal (el usuario)
                                        null,      // Credentials (no se necesitan)
                                        authorities // Authorities (roles)
                                );

                        // Establecer detalles adicionales del request
                        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                        // Establecer la autenticación en el contexto de seguridad
                        SecurityContextHolder.getContext().setAuthentication(authToken);

                        log.debug("User '{}' authenticated successfully", username);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Cannot set user authentication: {}", e.getMessage());
        }

        // Continuar con la cadena de filtros
        filterChain.doFilter(request, response);
    }
}