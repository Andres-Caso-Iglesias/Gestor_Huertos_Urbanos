package com.gestor.huertos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "huertos")
@Getter
@Setter
public class Huerto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String ubicacion;

    @OneToMany(mappedBy = "huerto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bancal> bancales = new ArrayList<>();
}