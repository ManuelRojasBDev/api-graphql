
package com.marobadev.springboot.apirestful_entrega1.infrastructure.persistence.Producto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.marobadev.springboot.apirestful_entrega1.application.DTOs.ProductoDTO;
import com.marobadev.springboot.apirestful_entrega1.domain.exceptions.EntityNotFoundException;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.repository.IProductoRepository;

@Repository
public class JpaProductoRepository {

    @Autowired
    private IProductoRepository productoRepository;

    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    public Producto getProductoById(Integer id) {
        return productoRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Producto", id.toString()));
    }

    public Producto saveProducto(ProductoDTO productoDto) {
        Producto producto = new Producto();

        producto.setNombre(productoDto.getNombre());
        producto.setDescripcion(productoDto.getDescripcion()); 
        producto.setPrecio(productoDto.getPrecio());   

        return productoRepository.save(producto);
    }

    public Producto updateProducto(Producto producto) {
        Producto existingProducto = productoRepository.findById(producto.getId())
        .orElseThrow(() -> new EntityNotFoundException("Producto", producto.getId().toString()));

        if (existingProducto != null) {
            existingProducto.setNombre(producto.getNombre());
            existingProducto.setDescripcion(producto.getDescripcion());
            existingProducto.setPrecio(producto.getPrecio());
            return productoRepository.save(existingProducto);
        }

        return null;
    }

    public Producto deleteProducto(Integer id) {
        Producto producto = productoRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Producto", id.toString()));

        if (producto != null) {
            productoRepository.delete(producto);
            return producto;
        }

        return null;
    }
}
