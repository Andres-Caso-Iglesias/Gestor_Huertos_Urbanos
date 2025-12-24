package com.gestor.huertos.service;

import com.gestor.huertos.model.Bancal;
import com.gestor.huertos.model.RegistroCultivo;
import com.gestor.huertos.model.Semilla;
import com.gestor.huertos.repository.BancalRepository;
import com.gestor.huertos.repository.HuertoRepository;
import com.gestor.huertos.repository.RegistroCultivoRepository;
import com.gestor.huertos.repository.SemillaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BancalService {

    private final BancalRepository bancalRepository;
    private final HuertoRepository huertoRepository;
    private final RegistroCultivoRepository registroCultivoRepository;
    private final SemillaRepository semillaRepository;

    @Autowired
    public BancalService(BancalRepository bancalRepository, HuertoRepository huertoRepository,
                         RegistroCultivoRepository registroCultivoRepository, SemillaRepository semillaRepository) {
        this.bancalRepository = bancalRepository;
        this.huertoRepository = huertoRepository;
        this.registroCultivoRepository = registroCultivoRepository;
        this.semillaRepository = semillaRepository;
    }

    public List<Bancal> getAllBancales() {
        return bancalRepository.findAll();
    }

    public Optional<Bancal> getBancalById(Long id) {
        return bancalRepository.findById(id);
    }

    public List<Bancal> getBancalesByHuertoId(Long huertoId) {
        return bancalRepository.findByHuertoId(huertoId);
    }

    public Bancal createBancal(Long huertoId, Bancal bancal) {
        return huertoRepository.findById(huertoId)
                .map(huerto -> {
                    bancal.setHuerto(huerto);
                    return bancalRepository.save(bancal);
                })
                .orElse(null);
    }

    public Optional<Bancal> updateBancal(Long id, Bancal bancalDetails) {
        return bancalRepository.findById(id)
                .map(bancal -> {
                    bancal.setNombre(bancalDetails.getNombre());
                    bancal.setDimensiones(bancalDetails.getDimensiones());
                    return bancalRepository.save(bancal);
                });
    }

    public boolean deleteBancal(Long id) {
        return bancalRepository.findById(id)
                .map(bancal -> {
                    // Eliminar registros de cultivo asociados
                    registroCultivoRepository.findByBancal(bancal).ifPresent(registroCultivoRepository::delete);
                    bancalRepository.delete(bancal);
                    return true;
                })
                .orElse(false);
    }

    public RegistroCultivo addRegistroCultivo(Long bancalId, RegistroCultivo registroCultivo) {
        return bancalRepository.findById(bancalId)
                .map(bancal -> {
                    registroCultivo.setBancal(bancal);
                    return registroCultivoRepository.save(registroCultivo);
                })
                .orElse(null);
    }

    public Optional<Bancal> assignSemillaToBancal(Long bancalId, Long semillaId) {
        Optional<Bancal> bancalOpt = bancalRepository.findById(bancalId);
        if (!bancalOpt.isPresent()) {
            return Optional.empty();
        }

        Bancal bancal = bancalOpt.get();
        if (semillaId == 0) {
            // Desasignar semilla y eliminar registro de cultivo
            bancal.setSemilla(null);
            registroCultivoRepository.findByBancal(bancal).ifPresent(registroCultivoRepository::delete);
        } else {
            Optional<Semilla> semillaOpt = semillaRepository.findById(semillaId);
            if (!semillaOpt.isPresent()) {
                return Optional.empty();
            }
            Semilla semilla = semillaOpt.get();
            bancal.setSemilla(semilla);

            // Crear o actualizar registro de cultivo
            Optional<RegistroCultivo> existingRegistro = registroCultivoRepository.findByBancal(bancal);
            RegistroCultivo registro;
            if (existingRegistro.isPresent()) {
                registro = existingRegistro.get();
                registro.setSemilla(semilla);
                registro.setFecha(LocalDate.now());
            } else {
                registro = new RegistroCultivo();
                registro.setBancal(bancal);
                registro.setSemilla(semilla);
                registro.setFecha(LocalDate.now());
            }
            registroCultivoRepository.save(registro);
        }

        return Optional.of(bancalRepository.save(bancal));
    }
}
