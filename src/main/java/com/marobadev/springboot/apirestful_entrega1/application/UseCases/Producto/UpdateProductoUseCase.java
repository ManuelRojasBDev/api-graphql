package com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.marobadev.springboot.apirestful_entrega1.application.DTOs.ProductoDTO;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;
import com.marobadev.springboot.apirestful_entrega1.infrastructure.persistence.Producto.JpaProductoRepository;

@Service
public class UpdateProductoUseCase {
    
    @Autowired
    private JpaProductoRepository jpaProductoRepository;

    public ResponseEntity<Producto> updateProducto(@PathVariable Integer id, @RequestBody ProductoDTO productoDto) {
        Producto producto = jpaProductoRepository.getProductoById(id);
        
        producto.setNombre(productoDto.getNombre());
        producto.setDescripcion(productoDto.getDescripcion());
        producto.setPrecio(productoDto.getPrecio());

        Producto updatedProducto = jpaProductoRepository.updateProducto(producto);

        if (updatedProducto != null) {
            return ResponseEntity.ok(updatedProducto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
