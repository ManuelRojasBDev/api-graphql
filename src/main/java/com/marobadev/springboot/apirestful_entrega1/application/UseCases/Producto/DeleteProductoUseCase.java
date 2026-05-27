package com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;
import com.marobadev.springboot.apirestful_entrega1.infrastructure.persistence.Producto.JpaProductoRepository;

@Service
public class DeleteProductoUseCase {

    @Autowired
    private JpaProductoRepository jpaProductoRepository;

    public ResponseEntity<Producto> deleteProducto(Integer id) {
        Producto deletedProducto = jpaProductoRepository.deleteProducto(id);
        
        if (deletedProducto != null) {
            return ResponseEntity.ok(deletedProducto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
