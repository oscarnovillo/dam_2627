package org.example.primerspring.data;

import org.example.primerspring.data.modelo.RolesEntity;
import org.example.primerspring.data.modelo.UserEntity;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RolesRepository extends ListCrudRepository<RolesEntity, UUID> {
    Optional<RolesEntity> findByRol(String roleAdmin);
}
