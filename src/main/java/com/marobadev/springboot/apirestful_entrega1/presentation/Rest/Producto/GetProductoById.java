package com.marobadev.springboot.apirestful_entrega1.presentation.Rest.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marobadev.springboot.apirestful_entrega1.application.UseCases.Producto.GetProductoByIdUseCase;
import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;

@RestController
@RequestMapping("/api/v1/productos")
public class GetProductoById {

    @Autowired
    private GetProductoByIdUseCase getProductoByIdUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Integer id) {
        return getProductoByIdUseCase.getProductoById(id);
    }
}
