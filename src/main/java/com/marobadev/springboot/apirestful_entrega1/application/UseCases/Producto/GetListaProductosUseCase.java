package com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;
import com.marobadev.springboot.apirestful_entrega1.infrastructure.persistence.Producto.JpaProductoRepository;

@Service
public class GetListaProductosUseCase {

    @Autowired
    private JpaProductoRepository jpaProductoRepository;

    public ResponseEntity<List<Producto>> getAllProductos() {
        List<Producto> productos = jpaProductoRepository.getAllProductos();
        return ResponseEntity.ok(productos);
    }
}
