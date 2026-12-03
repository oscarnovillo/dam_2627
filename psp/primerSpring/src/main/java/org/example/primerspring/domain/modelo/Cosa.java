package org.example.primerspring.domain.modelo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

public record Cosa(
        int id ,
        int userId,
        String nombre,
        String descripcion
) {


}



