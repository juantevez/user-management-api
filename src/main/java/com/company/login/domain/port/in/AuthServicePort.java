package com.company.login.domain.port.in;

import com.company.login.domain.model.User;

/**
 * PUERTO DE ENTRADA (Input Port)
 * Define los casos de uso que la aplicación ofrece
 * Esta interfaz será implementada por la capa de aplicación
 */
public interface AuthServicePort {

    /**
     * Registra un nuevo usuario en el sistema
     * @param user Usuario a registrar
     * @return Usuario registrado con ID generado
     */
    User register(User user);

    /**
     * Autentica un usuario y genera un token JWT
     * @param username Nombre de usuario o email
     * @param password Contraseña
     * @return Token JWT
     */
    String login(String username, String password);

    /**
     * Obtiene un usuario por su ID
     * @param id ID del usuario
     * @return Usuario encontrado
     */
    User getUserById(Long id);

    /**
     * Obtiene un usuario por su username
     * @param username Username del usuario
     * @return Usuario encontrado
     */
    User getUserByUsername(String username);
}