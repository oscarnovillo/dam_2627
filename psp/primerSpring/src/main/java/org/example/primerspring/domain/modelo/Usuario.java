package org.example.primerspring.domain.modelo;

import lombok.With;

@With
public record Usuario(
    Long id,
    String username,
    String password,
    String email,
    String nombre,
    String rol,
    String codigoActivacion,
    Boolean activado,
    Boolean twoFactorEnabled,
    String twoFactorSecret
) {

    public Usuario(Long id, String username, String password, String email, String nombre, String rol, String codigoActivacion, Boolean twoFactorEnabled) {
        this(id, username, password, email, nombre, rol,  codigoActivacion,false,twoFactorEnabled,"");
    }

    public Usuario set2FA(Boolean enabled, String secret) {
        return new Usuario(this.id, this.username, this.password, this.email, this.nombre, this.rol, this.codigoActivacion,this.activado,enabled, secret);
    }
}
