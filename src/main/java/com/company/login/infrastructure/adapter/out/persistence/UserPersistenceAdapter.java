package com.company.login.infrastructure.adapter.out.persistence;

import com.company.login.domain.model.User;
import com.company.login.domain.port.out.UserPort;
import com.company.login.infrastructure.adapter.out.persistence.entity.UserEntity;
import com.company.login.infrastructure.adapter.out.persistence.mapper.UserMapper;
import com.company.login.infrastructure.adapter.out.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * CAPA DE INFRAESTRUCTURA - Adaptador de Persistencia
 * Implementa el puerto de salida (UserPort) conectando el dominio con la base de datos
 * Este adaptador traduce las llamadas del dominio a operaciones de JPA
 */
@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserPort {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public User save(User user) {
        UserEntity entity = userMapper.toEntity(user);
        UserEntity savedEntity = userRepository.save(entity);
        return userMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}