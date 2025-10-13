package com.api.e_commerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
    private Long id;
    
    @NotBlank(message = "El detalle del pedido es obligatorio")
    private String detalle;
    
    @NotNull(message = "El ID del usuario es obligatorio")
    private Long usuarioId;
    
    private String usuarioNombre;
    private String usuarioEmail;
}
