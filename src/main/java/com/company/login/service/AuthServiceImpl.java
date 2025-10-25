package com.company.login.service;

import com.company.login.domain.model.User;
import com.company.login.domain.port.in.AuthServicePort;
import com.company.login.domain.port.out.UserPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * CAPA DE APLICACIÓN - Implementación del Servicio de Autenticación
 * Orquesta la lógica de negocio usando los puertos de entrada y salida
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthServiceImpl implements AuthServicePort {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);
    private final UserPort userPort;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public User register(User user) {
        log.info("Registering new user: {}", user.getUsername());

        // Validaciones de negocio
        if (userPort.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("Username already exists: " + user.getUsername());
        }

        if (userPort.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + user.getEmail());
        }

        // Preparar usuario para registro
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus(User.UserStatus.ACTIVE);
        user.setRole(User.Role.USER);
        user.setEmailVerified(false);
        user.setFailedLoginAttempts(0);
        user.setTwoFactorEnabled(false);
        user.setTermsAccepted(true);
        user.setTermsAcceptedDate(LocalDateTime.now());
        user.setPrivacyPolicyAccepted(true);
        user.setMarketingEmailsEnabled(false);

        User savedUser = userPort.save(user);
        log.info("User registered successfully: {}", savedUser.getUsername());

        return savedUser;
    }

    @Override
    public String login(String username, String password) {
        log.info("Login attempt for user: {}", username);

        User user = userPort.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        // Verificar estado de la cuenta
        if (user.isAccountLocked()) {
            throw new IllegalStateException("Account is locked until: " + user.getAccountLockedUntil());
        }

        if (!user.isActive()) {
            throw new IllegalStateException("Account is not active. Status: " + user.getStatus());
        }

        // Verificar contraseña
        if (!passwordEncoder.matches(password, user.getPassword())) {
            user.incrementFailedLoginAttempts();
            userPort.save(user);
            log.warn("Failed login attempt for user: {}. Attempts: {}",
                    username, user.getFailedLoginAttempts());
            throw new IllegalArgumentException("Invalid credentials");
        }

        // Login exitoso
        user.resetFailedLoginAttempts();
        user.updateLastLogin();
        userPort.save(user);

        String token = jwtService.generateToken(user);
        log.info("User logged in successfully: {}", username);

        return token;
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserByUsername(String username) {
        return userPort.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));
    }
}