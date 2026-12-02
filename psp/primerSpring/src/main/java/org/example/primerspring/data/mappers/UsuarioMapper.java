package org.example.primerspring.data.mappers;

import org.example.primerspring.data.modelo.UserEntity;
import org.example.primerspring.domain.modelo.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(source = "name", target = "username")
    Usuario toModel(UserEntity entity);

    @Mapping(source = "username", target = "name")
    UserEntity toEntity(Usuario usuario);

    List<Usuario> toModelList(List<UserEntity> entities);
}
