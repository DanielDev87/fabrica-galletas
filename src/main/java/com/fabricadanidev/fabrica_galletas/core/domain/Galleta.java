package com.fabricadanidev.fabrica_galletas.core.domain;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class Galleta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String sabor;
    private double precio;

    @ManyToMany // Relación de muchos a muchos con Ingrediente
    private List<Ingrediente> ingredientes;

}
