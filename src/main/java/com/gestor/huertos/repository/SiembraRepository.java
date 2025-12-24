package com.gestor.huertos.repository;

import com.gestor.huertos.model.Siembra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SiembraRepository extends JpaRepository<Siembra, Long> {
    List<Siembra> findByRegistroCultivoId(Long registroCultivoId);
    List<Siembra> findBySemillaId(Long semillaId);
}
