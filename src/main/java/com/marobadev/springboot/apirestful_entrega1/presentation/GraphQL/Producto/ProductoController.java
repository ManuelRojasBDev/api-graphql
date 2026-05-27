package com.marobadev.springboot.apirestful_entrega1.presentation.GraphQL.Producto;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.marobadev.springboot.apirestful_entrega1.application.DTOs.ProductoDTO;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;
import com.marobadev.springboot.apirestful_entrega1.infrastructure.persistence.Producto.JpaProductoRepository;

@Controller
public class ProductoController {

    private JpaProductoRepository jpaProductoRepository;

    public ProductoController(JpaProductoRepository jpaProductoRepository) {
        this.jpaProductoRepository = jpaProductoRepository;
    }

    @QueryMapping
    public List<Producto> productos() {
        return jpaProductoRepository.getAllProductos();
    }

    @QueryMapping
    public Producto producto(@Argument Integer id) {
        return jpaProductoRepository.getProductoById(id);
    }

    @MutationMapping
    public Producto crearProducto(@Argument String nombre, @Argument String descripcion, @Argument Double precio) {
        ProductoDTO productoDTO = new ProductoDTO(nombre, descripcion, precio);
        
        return jpaProductoRepository.saveProducto(productoDTO);
    }

    @MutationMapping
    public Producto actualizarProducto(@Argument Integer id, @Argument String nombre, @Argument String descripcion, @Argument Double precio) {
        Producto producto = new Producto(id, nombre, descripcion, precio);
        
        return jpaProductoRepository.updateProducto(producto);
    }

    @MutationMapping
    public Producto eliminarProducto(@Argument Integer id) {
        return jpaProductoRepository.deleteProducto(id);
    }
}
