package com.marobadev.springboot.apirestful_entrega1.presentation.Rest.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marobadev.springboot.apirestful_entrega1.application.DTOs.ProductoDTO;
import com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto.CreateProductoUseCase;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos")
public class CreateProducto {

    @Autowired
    public CreateProductoUseCase createProductoUseCase;

    @PostMapping
    public ResponseEntity<Producto> createProducto(@Valid @RequestBody ProductoDTO productoDTO) {
        return createProductoUseCase.createProducto(productoDTO);
    }
}
