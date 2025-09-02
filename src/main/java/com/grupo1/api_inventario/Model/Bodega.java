package com.grupo1.api_inventario.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Bodega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String ubicacion;

}