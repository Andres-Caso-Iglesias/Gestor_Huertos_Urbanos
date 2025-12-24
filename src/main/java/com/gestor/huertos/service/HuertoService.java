package com.gestor.huertos.service;

import com.gestor.huertos.model.Bancal;
import com.gestor.huertos.model.Huerto;
import com.gestor.huertos.model.Semilla;
import com.gestor.huertos.repository.HuertoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HuertoService {

    @Autowired
    private HuertoRepository huertoRepository;

    @Autowired
    private BancalService bancalService;

    @Autowired
    private SemillaService semillaService;

    // Métodos para huertos
    public List<Huerto> getAllHuertos() {
        return huertoRepository.findAll();
    }

    public Optional<Huerto> getHuertoById(Long id) {
        return huertoRepository.findById(id);
    }

    public Huerto createHuerto(Huerto huerto) {
        return huertoRepository.save(huerto);
    }

    public Optional<Huerto> updateHuerto(Long id, Huerto huertoDetails) {
        return huertoRepository.findById(id)
                .map(huerto -> {
                    huerto.setNombre(huertoDetails.getNombre());
                    huerto.setUbicacion(huertoDetails.getUbicacion());
                    return huertoRepository.save(huerto);
                });
    }

    public boolean deleteHuerto(Long id) {
        return huertoRepository.findById(id)
                .map(huerto -> {
                    huertoRepository.delete(huerto);
                    return true;
                })
                .orElse(false);
    }

    // Métodos para bancales
    public List<Bancal> getAllBancales() {
        return bancalService.getAllBancales();
    }

    public List<Bancal> getBancalesByHuertoId(Long huertoId) {
        return bancalService.getBancalesByHuertoId(huertoId);
    }

    public Bancal addBancalToHuerto(Long huertoId, Bancal bancal) {
        return bancalService.createBancal(huertoId, bancal);
    }

    public Optional<Bancal> getBancalById(Long id) {
        return bancalService.getBancalById(id);
    }

    public Optional<Bancal> updateBancal(Long id, Bancal bancalDetails) {
        return bancalService.updateBancal(id, bancalDetails);
    }

    public boolean deleteBancal(Long id) {
        return bancalService.deleteBancal(id);
    }

    public Optional<Bancal> assignSemillaToBancal(Long bancalId, Long semillaId) {
        return bancalService.assignSemillaToBancal(bancalId, semillaId);
    }

    // Métodos para semillas
    public List<Semilla> getAllSemillas() {
        return semillaService.getAllSemillas();
    }

    public Optional<Semilla> getSemillaById(Long id) {
        return semillaService.getSemillaById(id);
    }

    public Semilla createSemilla(Semilla semilla) {
        return semillaService.createSemilla(semilla);
    }

    public Optional<Semilla> updateSemilla(Long id, Semilla semillaDetails) {
        return semillaService.updateSemilla(id, semillaDetails);
    }

    public boolean deleteSemilla(Long id) {
        return semillaService.deleteSemilla(id);
    }
}