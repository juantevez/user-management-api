package com.company.login.infrastructure.adapter.out.persistence.mapper;

import com.company.login.domain.model.User;
import com.company.login.infrastructure.adapter.out.persistence.entity.UserEntity;
import org.mapstruct.Mapper;

/**
 * CAPA DE INFRAESTRUCTURA - Mapper de Persistencia
 * Convierte entre el modelo de dominio (User) y la entidad JPA (UserEntity)
 * MapStruct genera automáticamente la implementación en tiempo de compilación
 */
@Mapper(componentModel = "spring")
public interface UserMapper {

    /**
     * Convierte de Entidad JPA a Modelo de Dominio
     * @param entity UserEntity de la base de datos
     * @return User del dominio
     */
    User toDomain(UserEntity entity);

    /**
     * Convierte de Modelo de Dominio a Entidad JPA
     * @param domain User del dominio
     * @return UserEntity para la base de datos
     */
    UserEntity toEntity(User domain);
}