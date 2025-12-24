package com.gestor.huertos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "semillas")
@Getter
@Setter
public class Semilla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 100)
    private String variedad;

    @Column
    private Integer cantidad;

    @Column(length = 100)
    private String proveedor;

    @Column(length = 500)
    private String notas;
}
