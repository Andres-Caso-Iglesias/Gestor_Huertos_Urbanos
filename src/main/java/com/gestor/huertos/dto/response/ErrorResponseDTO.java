package com.gestor.huertos.dto.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ErrorResponseDTO {
    // Getters y setters
    private String message;
    private String details;

    public ErrorResponseDTO(String message, String details) {
        this.message = message;
        this.details = details;
    }

}
