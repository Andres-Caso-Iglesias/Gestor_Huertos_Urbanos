package com.gestor.huertos.dto;

import com.gestor.huertos.model.Semilla;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SemillaDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres")
    private String nombre;

    @Size(max = 100, message = "La variedad no puede exceder los 100 caracteres")
    private String variedad;

    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidad;

    @Size(max = 100, message = "El proveedor no puede exceder los 100 caracteres")
    private String proveedor;

    @Size(max = 500, message = "Las notas no pueden exceder los 500 caracteres")
    private String notas;

    public SemillaDTO() {}

    public SemillaDTO(Semilla semilla) {
        this.id = semilla.getId();
        this.nombre = semilla.getNombre();
        this.variedad = semilla.getVariedad();
        this.cantidad = semilla.getCantidad();
        this.proveedor = semilla.getProveedor();
        this.notas = semilla.getNotas();
    }

    public Semilla toEntity() {
        Semilla semilla = new Semilla();
        semilla.setId(this.id);
        semilla.setNombre(this.nombre);
        semilla.setVariedad(this.variedad);
        semilla.setCantidad(this.cantidad);
        semilla.setProveedor(this.proveedor);
        semilla.setNotas(this.notas);
        return semilla;
    }
}
