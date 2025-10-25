package com.company.login.domain.port.out;

import com.company.login.domain.model.User;

import java.util.Optional;

/**
 * PUERTO DE SALIDA (Output Port)
 * Define las operaciones de persistencia que necesita el dominio
 * Esta interfaz será implementada por la capa de infraestructura
 */
public interface UserPort {

    /**
     * Guarda o actualiza un usuario
     * @param user Usuario a guardar
     * @return Usuario guardado
     */
    User save(User user);

    /**
     * Busca un usuario por ID
     * @param id ID del usuario
     * @return Optional con el usuario si existe
     */
    Optional<User> findById(Long id);

    /**
     * Busca un usuario por username
     * @param username Username del usuario
     * @return Optional con el usuario si existe
     */
    Optional<User> findByUsername(String username);

    /**
     * Busca un usuario por email
     * @param email Email del usuario
     * @return Optional con el usuario si existe
     */
    Optional<User> findByEmail(String email);

    /**
     * Verifica si existe un usuario con el username dado
     * @param username Username a verificar
     * @return true si existe, false si no
     */
    boolean existsByUsername(String username);

    /**
     * Verifica si existe un usuario con el email dado
     * @param email Email a verificar
     * @return true si existe, false si no
     */
    boolean existsByEmail(String email);

    /**
     * Elimina un usuario por ID
     * @param id ID del usuario a eliminar
     */
    void deleteById(Long id);
}