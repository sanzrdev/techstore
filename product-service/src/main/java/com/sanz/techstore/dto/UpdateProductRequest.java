package com.sanz.techstore.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record UpdateProductRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
        String name,

        @Size(max = 255, message = "la descripcion no puede superar los 255 caracteres")
        String description,

        @NotNull(message = "el precio es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
        BigDecimal price,

        @NotNull(message = "el stock esobligatorio")
        @Min(value = 0, message = "el stock no puede ser negativo")
        Integer stock
) {
}
