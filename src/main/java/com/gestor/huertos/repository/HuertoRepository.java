package com.gestor.huertos.repository;

import com.gestor.huertos.model.Huerto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HuertoRepository extends JpaRepository<Huerto, Long> {
    // Métodos adicionales si son necesarios
}
