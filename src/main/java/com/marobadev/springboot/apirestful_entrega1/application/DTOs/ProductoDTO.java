package com.marobadev.springboot.apirestful_entrega1.application.DTOs;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductoDTO {
    
    @NotBlank(message = "El Nombre del Producto es Obligatorio")
    private String nombre;
    @NotBlank(message = "La Descripción del Producto es Obligatoria")
    private String descripcion;
    @NotNull(message = "El Precio del Producto es Obligatorio")
    @Min(value=1, message = "El Precio del Producto debe ser mayor a cero")
    private Double precio;

    public ProductoDTO(@NotBlank(message = "El Nombre del Producto es Obligatorio") String nombre,
            @NotBlank(message = "La Descripción del Producto es Obligatoria") String descripcion,
            @NotNull(message = "El Precio del Producto es Obligatorio") @Min(value = 1, message = "El Precio del Producto debe ser mayor a cero") Double precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
