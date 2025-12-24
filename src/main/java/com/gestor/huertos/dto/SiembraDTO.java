package com.gestor.huertos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SiembraDTO {
    private Long id;

    @Min(value = 1, message = "La cantidad sembrada debe ser mayor que 0")
    private Integer cantidadSembrada;

    @Size(max = 500, message = "Las notas no pueden exceder los 500 caracteres")
    private String notas;

    public SiembraDTO() {
    }

    public SiembraDTO(com.gestor.huertos.model.Siembra siembra) {
        this.id = siembra.getId();
        this.cantidadSembrada = siembra.getCantidadSembrada();
        this.notas = siembra.getNotas();
    }
}
