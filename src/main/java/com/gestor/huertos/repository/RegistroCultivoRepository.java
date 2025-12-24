package com.gestor.huertos.repository;

import com.gestor.huertos.model.Bancal;
import com.gestor.huertos.model.RegistroCultivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface RegistroCultivoRepository extends JpaRepository<RegistroCultivo, Long> {
    Optional<RegistroCultivo> findByBancal(Bancal bancal);

    @Query("SELECT rc FROM RegistroCultivo rc JOIN rc.bancal b JOIN b.huerto h WHERE h.id = :huertoId AND rc.fecha >= :startDate")
    List<RegistroCultivo> findByHuertoIdAndDateAfter(@Param("huertoId") Long huertoId, @Param("startDate") LocalDate startDate);
}
