package com.marobadev.springboot.apirestful_entrega1.domain.exceptions;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorDetail {
    private String code;
    private String message;
    private String timestamp;
    private List<String> details; // Para validaciones de campos
    
    public ErrorDetail(String code, String message) {
        this.code = code;
        this.message = message;
        this.timestamp = LocalDateTime.now().toString();
        this.details = null;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public List<String> getDetails() {
        return details;
    }

    public void setDetails(List<String> details) {
        this.details = details;
    }
}
