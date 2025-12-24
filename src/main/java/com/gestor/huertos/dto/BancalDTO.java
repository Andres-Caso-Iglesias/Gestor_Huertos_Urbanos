package com.gestor.huertos.dto;

import com.gestor.huertos.model.Bancal;
import com.gestor.huertos.model.Huerto;
import com.gestor.huertos.model.Semilla;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BancalDTO {
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres")
    private String nombre;

    @Size(max = 50, message = "Las dimensiones no pueden exceder los 50 caracteres")
    private String dimensiones;

    private Long huertoId;

    private Long semillaId;

    public BancalDTO() {}

    public BancalDTO(Bancal bancal) {
        this.id = bancal.getId();
        this.nombre = bancal.getNombre();
        this.dimensiones = bancal.getDimensiones();
        this.huertoId = bancal.getHuerto() != null ? bancal.getHuerto().getId() : null;
        this.semillaId = bancal.getSemilla() != null ? bancal.getSemilla().getId() : null;
    }

    public Bancal toEntity() {
        Bancal bancal = new Bancal();
        bancal.setId(this.id);
        bancal.setNombre(this.nombre);
        bancal.setDimensiones(this.dimensiones);
        if (this.huertoId != null) {
            Huerto huerto = new Huerto();
            huerto.setId(this.huertoId);
            bancal.setHuerto(huerto);
        }
        if (this.semillaId != null) {
            Semilla semilla = new Semilla();
            semilla.setId(this.semillaId);
            bancal.setSemilla(semilla);
        }
        return bancal;
    }
}
