package com.marobadev.springboot.apirestful_entrega1.infrastructure.Common;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.marobadev.springboot.apirestful_entrega1.domain.exceptions.BusinessException;
import com.marobadev.springboot.apirestful_entrega1.domain.exceptions.ErrorDetail;

import jakarta.persistence.EntityNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    // Manejo de excepciones de dominio (Personalizadas)
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorDetail> handleNotFound(EntityNotFoundException ex) {
        ErrorDetail error = new ErrorDetail("RESOURCE_NOT_FOUND", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Traduce cualquier otra BusinessException a un 400 Bad Request
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorDetail> handleBusiness(BusinessException ex) {
        ErrorDetail error = new ErrorDetail("BAD_REQUEST_ERROR", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // Manejo de errores de validación (@Valid de Spring)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetail> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> error.getField() + ": " + error.getDefaultMessage())
            .toList();

        ErrorDetail error = new ErrorDetail("INVALID_INPUT", "Error en los datos enviados");
        error.setDetails(errors);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // Errores inesperados (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetail> handleGeneral(Exception ex) {
        ErrorDetail error = new ErrorDetail("INTERNAL_SERVER_ERROR", "Ocurrió un error inesperado");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
