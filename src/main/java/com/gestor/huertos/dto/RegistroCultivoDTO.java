package com.gestor.huertos.dto;

import com.gestor.huertos.model.Bancal;
import com.gestor.huertos.model.RegistroCultivo;
import com.gestor.huertos.model.Semilla;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RegistroCultivoDTO {
    private Long id;
    private Long bancalId;
    private Long semillaId;
    private LocalDate fecha;

    public RegistroCultivoDTO() {}

    public RegistroCultivoDTO(RegistroCultivo registro) {
        this.id = registro.getId();
        this.bancalId = registro.getBancal() != null ? registro.getBancal().getId() : null;
        this.semillaId = registro.getSemilla() != null ? registro.getSemilla().getId() : null;
        this.fecha = registro.getFecha();
    }

    public RegistroCultivo toEntity() {
        RegistroCultivo registro = new RegistroCultivo();
        registro.setId(this.id);
        if (this.bancalId != null) {
            Bancal bancal = new Bancal();
            bancal.setId(this.bancalId);
            registro.setBancal(bancal);
        }
        if (this.semillaId != null) {
            Semilla semilla = new Semilla();
            semilla.setId(this.semillaId);
            registro.setSemilla(semilla);
        }
        registro.setFecha(this.fecha);
        return registro;
    }
}
