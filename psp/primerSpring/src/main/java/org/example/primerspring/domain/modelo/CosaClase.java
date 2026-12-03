package org.example.primerspring.domain.modelo;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CosaClase
{
    private int id ;
    private int userId;
    private String nombre;
    private String descripcion;
}