package com.gestor.huertos.service;

import com.gestor.huertos.model.Semilla;
import com.gestor.huertos.repository.SemillaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SemillaService {

    @Autowired
    private SemillaRepository semillaRepository;

    public List<Semilla> getAllSemillas() {
        return semillaRepository.findAll();
    }

    public Optional<Semilla> getSemillaById(Long id) {
        return semillaRepository.findById(id);
    }

    public Semilla createSemilla(Semilla semilla) {
        return semillaRepository.save(semilla);
    }

    public Optional<Semilla> updateSemilla(Long id, Semilla semillaDetails) {
        return semillaRepository.findById(id)
                .map(semilla -> {
                    semilla.setNombre(semillaDetails.getNombre());
                    semilla.setVariedad(semillaDetails.getVariedad());
                    semilla.setCantidad(semillaDetails.getCantidad());
                    semilla.setProveedor(semillaDetails.getProveedor());
                    semilla.setNotas(semillaDetails.getNotas());
                    return semillaRepository.save(semilla);
                });
    }

    public boolean deleteSemilla(Long id) {
        return semillaRepository.findById(id)
                .map(semilla -> {
                    semillaRepository.delete(semilla);
                    return true;
                })
                .orElse(false);
    }
}
