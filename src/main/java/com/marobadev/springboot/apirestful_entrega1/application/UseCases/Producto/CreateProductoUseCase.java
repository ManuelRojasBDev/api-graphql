package com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.marobadev.springboot.apirestful_entrega1.application.DTOs.ProductoDTO;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;
import com.marobadev.springboot.apirestful_entrega1.infrastructure.persistence.Producto.JpaProductoRepository;

@Service
public class CreateProductoUseCase {

    @Autowired
    private JpaProductoRepository jpaProductoRepository;

    public ResponseEntity<Producto> createProducto(ProductoDTO productoDTO) {
        Producto savedProducto = jpaProductoRepository.saveProducto(productoDTO);
        return ResponseEntity.ok(savedProducto);
    }
}
