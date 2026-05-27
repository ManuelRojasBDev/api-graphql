package com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marobadev.springboot.apirestful_entrega1.domain.models.Producto.entity.Producto;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Integer>{
  
} 