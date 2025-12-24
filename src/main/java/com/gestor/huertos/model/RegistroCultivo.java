package com.gestor.huertos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "registro_cultivo")
@Getter
@Setter
public class RegistroCultivo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "bancal_id", nullable = false)
    private Bancal bancal;

    @OneToOne
    @JoinColumn(name = "semilla_id")
    private Semilla semilla;

    @Column(nullable = false)
    private LocalDate fecha;
}
