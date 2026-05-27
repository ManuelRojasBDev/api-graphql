package com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;
import com.marobadev.springboot.apirestful_entrega1.infrastructure.persistence.Producto.JpaProductoRepository;

@Service
public class GetProductoByIdUseCase {

    @Autowired
    private JpaProductoRepository jpaProductoRepository;

    public ResponseEntity<Producto> getProductoById(@PathVariable Integer id) {
        Producto producto = jpaProductoRepository.getProductoById(id);
        
        if (producto != null) {
            return ResponseEntity.ok(producto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
