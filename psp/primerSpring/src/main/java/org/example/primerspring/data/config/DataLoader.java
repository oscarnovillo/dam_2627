package org.example.primerspring.data.config;


import org.example.primerspring.data.RolesRepository;
import org.example.primerspring.data.UserRepository;
import org.example.primerspring.data.modelo.RolesEntity;
import org.example.primerspring.data.modelo.UserEntity;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
@Profile("dev")
public class DataLoader {

    @Bean
    ApplicationRunner cargarUsuarios(UserRepository repo, RolesRepository rolesRepo,PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {

                RolesEntity admin = rolesRepo.findByRol("ROLE_ADMIN").orElseThrow();
                RolesEntity user = rolesRepo.findByRol("ROLE_USER").orElseThrow();


                repo.save(UserEntity.builder()
                        .name("admin")
                        .password(encoder.encode("admin123"))
                        .nombre("Administrador")
                        .email("admin@example.com")
                        .twoFactorEnabled(false)
                        .activado(true)
                        .roles(new HashSet<>(Set.of(admin, user)))
                        .build());

                repo.save(UserEntity.builder()
                        .name("oscar")
                        .password(encoder.encode("oscar"))
                        .nombre("Administrador")
                        .email("admin@example.com")
                        .twoFactorEnabled(false)
                        .activado(true)
                        .roles(new HashSet<>(Set.of(admin, user)))
                        .build());

            }
        };
    }
}
