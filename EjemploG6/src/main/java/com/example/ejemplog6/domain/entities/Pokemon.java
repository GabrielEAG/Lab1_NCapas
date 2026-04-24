package com.example.ejemplog6.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Pokemon {
    private String Nombre;
    private String Tipo;
    private String Debilidades;
    private String Zona;
    private String Region;
}
