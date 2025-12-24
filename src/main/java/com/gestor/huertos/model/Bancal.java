package com.gestor.huertos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "bancales")
@Getter
@Setter
public class Bancal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String dimensiones;

    @ManyToOne
    @JoinColumn(name = "huerto_id", nullable = false)
    private Huerto huerto;

    @OneToOne
    @JoinColumn(name = "semilla_id")
    private Semilla semilla;
}