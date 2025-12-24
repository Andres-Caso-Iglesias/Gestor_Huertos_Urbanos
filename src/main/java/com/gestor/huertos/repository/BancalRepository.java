package com.gestor.huertos.repository;

import com.gestor.huertos.model.Bancal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface BancalRepository extends JpaRepository<Bancal, Long> {
    List<Bancal> findByHuertoId(Long huertoId);
    // Métodos adicionales si son necesarios
}
