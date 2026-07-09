package com.vcsoft.prueba.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequestDTO {
    
    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(max = 100)
    private String nombre;

    @NotBlank(message = "La descripción del producto es obligatoria")
    @Size(max = 250)
    private String descripcion;

    @NotNull(message = "El precio del producto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio del producto debe ser mayor a 0")
    private BigDecimal precio;
    
    @NotNull(message = "La cantidad del producto es obligatoria")
    @Min(value = 0, message = "La cantidad del producto debe ser mayor o igual a 0")
    private Integer cantidad;
}
