package com.marobadev.springboot.apirestful_entrega1.domain.exceptions;

public abstract class BusinessException extends RuntimeException {
    protected BusinessException(String message) {
        super(message);
    }
}