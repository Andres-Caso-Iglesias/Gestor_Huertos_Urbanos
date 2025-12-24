package com.gestor.huertos.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Siembra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "registro_cultivo_id")
    private RegistroCultivo registroCultivo;

    @ManyToOne
    @JoinColumn(name = "semilla_id")
    private Semilla semilla;

    private Integer cantidadSembrada;
    private String notas;
}
