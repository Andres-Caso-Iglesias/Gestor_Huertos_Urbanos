package com.gestor.huertos.controller;

import com.gestor.huertos.dto.BancalDTO;
import com.gestor.huertos.dto.HuertoDTO;
import com.gestor.huertos.dto.SemillaDTO;
import com.gestor.huertos.model.*;
import com.gestor.huertos.service.HuertoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class HuertoController {

    private final HuertoService huertoService;

    @Autowired
    public HuertoController(HuertoService huertoService) {
        this.huertoService = huertoService;
    }

    // Endpoints para Huerto
    @GetMapping("/huertos")
    public ResponseEntity<List<HuertoDTO>> getAllHuertos() {
        List<HuertoDTO> huertos = huertoService.getAllHuertos().stream()
                .map(HuertoDTO::new)
                .collect(Collectors.toList());
        return new ResponseEntity<>(huertos, HttpStatus.OK);
    }

    @GetMapping("/huertos/{id}")
    public ResponseEntity<HuertoDTO> getHuertoById(@PathVariable Long id) {
        return huertoService.getHuertoById(id)
                .map(huerto -> new ResponseEntity<>(new HuertoDTO(huerto), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/huertos")
    public ResponseEntity<HuertoDTO> createHuerto(@Valid @RequestBody HuertoDTO huertoDTO) {
        Huerto huerto = huertoDTO.toEntity();
        Huerto createdHuerto = huertoService.createHuerto(huerto);
        return new ResponseEntity<>(new HuertoDTO(createdHuerto), HttpStatus.CREATED);
    }

    @PutMapping("/huertos/{id}")
    public ResponseEntity<HuertoDTO> updateHuerto(@PathVariable Long id, @Valid @RequestBody HuertoDTO huertoDTO) {
        return huertoService.updateHuerto(id, huertoDTO.toEntity())
                .map(updated -> new ResponseEntity<>(new HuertoDTO(updated), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/huertos/{id}")
    public ResponseEntity<Void> deleteHuerto(@PathVariable Long id) {
        boolean deleted = huertoService.deleteHuerto(id);
        return deleted
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Endpoints para Bancal
    @GetMapping("/bancales")
    public ResponseEntity<List<BancalDTO>> getAllBancales() {
        List<BancalDTO> bancales = huertoService.getAllBancales().stream()
                .map(BancalDTO::new)
                .collect(Collectors.toList());
        return new ResponseEntity<>(bancales, HttpStatus.OK);
    }

    @GetMapping("/huertos/{huertoId}/bancales")
    public ResponseEntity<List<BancalDTO>> getBancalesByHuertoId(@PathVariable Long huertoId) {
        List<BancalDTO> bancales = huertoService.getBancalesByHuertoId(huertoId).stream()
                .map(BancalDTO::new)
                .collect(Collectors.toList());
        return new ResponseEntity<>(bancales, HttpStatus.OK);
    }

    @GetMapping("/bancales/{id}")
    public ResponseEntity<BancalDTO> getBancalById(@PathVariable Long id) {
        return huertoService.getBancalById(id)
                .map(bancal -> new ResponseEntity<>(new BancalDTO(bancal), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/huertos/{huertoId}/bancales")
    public ResponseEntity<BancalDTO> addBancalToHuerto(@PathVariable Long huertoId, @Valid @RequestBody BancalDTO bancalDTO) {
        Bancal bancal = bancalDTO.toEntity();
        Bancal addedBancal = huertoService.addBancalToHuerto(huertoId, bancal);
        if (addedBancal != null) {
            return new ResponseEntity<>(new BancalDTO(addedBancal), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/bancales/{id}")
    public ResponseEntity<BancalDTO> updateBancal(@PathVariable Long id, @Valid @RequestBody BancalDTO bancalDTO) {
        return huertoService.updateBancal(id, bancalDTO.toEntity())
                .map(updated -> new ResponseEntity<>(new BancalDTO(updated), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/bancales/{id}")
    public ResponseEntity<Void> deleteBancal(@PathVariable Long id) {
        boolean deleted = huertoService.deleteBancal(id);
        return deleted
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Endpoint para asignar/desasignar semilla a un bancal
    @PutMapping("/bancales/{bancalId}/semilla/{semillaId}")
    public ResponseEntity<BancalDTO> assignSemillaToBancal(@PathVariable Long bancalId, @PathVariable Long semillaId) {
        return huertoService.assignSemillaToBancal(bancalId, semillaId)
                .map(bancal -> new ResponseEntity<>(new BancalDTO(bancal), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Endpoints para Semilla
    @GetMapping("/semillas")
    public ResponseEntity<List<SemillaDTO>> getAllSemillas() {
        List<SemillaDTO> semillas = huertoService.getAllSemillas().stream()
                .map(SemillaDTO::new)
                .collect(Collectors.toList());
        return new ResponseEntity<>(semillas, HttpStatus.OK);
    }

    @GetMapping("/semillas/{id}")
    public ResponseEntity<SemillaDTO> getSemillaById(@PathVariable Long id) {
        return huertoService.getSemillaById(id)
                .map(semilla -> new ResponseEntity<>(new SemillaDTO(semilla), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/semillas")
    public ResponseEntity<SemillaDTO> createSemilla(@Valid @RequestBody SemillaDTO semillaDTO) {
        Semilla semilla = semillaDTO.toEntity();
        Semilla createdSemilla = huertoService.createSemilla(semilla);
        return new ResponseEntity<>(new SemillaDTO(createdSemilla), HttpStatus.CREATED);
    }

    @PutMapping("/semillas/{id}")
    public ResponseEntity<SemillaDTO> updateSemilla(@PathVariable Long id, @Valid @RequestBody SemillaDTO semillaDTO) {
        return huertoService.updateSemilla(id, semillaDTO.toEntity())
                .map(updated -> new ResponseEntity<>(new SemillaDTO(updated), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/semillas/{id}")
    public ResponseEntity<Void> deleteSemilla(@PathVariable Long id) {
        boolean deleted = huertoService.deleteSemilla(id);
        return deleted
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}