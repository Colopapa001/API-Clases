package com.api.e_commerce.dto;

import lombok.Data;
import java.util.List;

@Data
public class ProductoUpdateDTO {
    private String nombre;
    private String descripcion;
    private Double precio;
    private List<Long> categoriasIds;
}
