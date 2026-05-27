package com.marobadev.springboot.apirestful_entrega1.domain.exceptions;

public class EntityNotFoundException extends BusinessException {
    public EntityNotFoundException(String entityName, String id) {
        super(String.format("%s con ID %s no fue encontrado", entityName, id));
    }
}