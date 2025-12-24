package com.gestor.huertos.dto;

import com.gestor.huertos.model.Huerto;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class HuertoDTO {
    private Long id;
    private String nombre;
    private String ubicacion;

    public HuertoDTO() {
    }

    public HuertoDTO(Huerto huerto) {
        this.id = huerto.getId();
        this.nombre = huerto.getNombre();
        this.ubicacion = huerto.getUbicacion();
    }

    public Huerto toEntity() {
        Huerto huerto = new Huerto();
        huerto.setId(this.id);
        huerto.setNombre(this.nombre);
        huerto.setUbicacion(this.ubicacion);
        return huerto;
    }
}
