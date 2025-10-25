package com.company.login.infrastructure.adapter.out.persistence.repository;

import com.company.login.infrastructure.adapter.out.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * CAPA DE INFRAESTRUCTURA - Repositorio JPA
 * Define las operaciones de acceso a datos para la entidad User
 */
@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    /**
     * Busca un usuario por username
     */
    Optional<UserEntity> findByUsername(String username);

    /**
     * Busca un usuario por email
     */
    Optional<UserEntity> findByEmail(String email);

    /**
     * Verifica si existe un usuario con el username dado
     */
    boolean existsByUsername(String username);

    /**
     * Verifica si existe un usuario con el email dado
     */
    boolean existsByEmail(String email);
}