package com.marobadev.springboot.apirestful_entrega1.presentation.Rest.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marobadev.springboot.apirestful_entrega1.application.DTOs.ProductoDTO;
import com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto.UpdateProductoUseCase;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos")
public class UpdateProducto {
    
    @Autowired
    private UpdateProductoUseCase updateProductoUseCase;

    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Integer id, @Valid @RequestBody ProductoDTO productoDto) {
        return updateProductoUseCase.updateProducto(id, productoDto);
    }
}
