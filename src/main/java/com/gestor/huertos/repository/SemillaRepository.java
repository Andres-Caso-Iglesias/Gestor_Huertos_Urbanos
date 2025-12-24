package com.gestor.huertos.repository;

import com.gestor.huertos.model.Semilla;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SemillaRepository extends JpaRepository<Semilla, Long> {
    // Métodos adicionales si son necesarios
    List<Semilla> findByNombreContainingIgnoreCase(String nombre);
}
