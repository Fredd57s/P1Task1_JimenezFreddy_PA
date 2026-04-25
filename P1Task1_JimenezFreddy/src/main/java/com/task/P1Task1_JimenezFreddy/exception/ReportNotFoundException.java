package com.task.P1Task1_JimenezFreddy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Reporte no encontrado en la base de datos")
public class ReportNotFoundException extends RuntimeException {

    public ReportNotFoundException(String id) {
        super("No se pudo encontrar el reporte con ID: " + id);
    }
}