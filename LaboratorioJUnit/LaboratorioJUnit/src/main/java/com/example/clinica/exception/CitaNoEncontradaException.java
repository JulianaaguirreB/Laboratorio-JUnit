package com.example.clinica.exception;

public class CitaNoEncontradaException extends RuntimeException {

    public CitaNoEncontradaException(Long id) {
        super("Cita no encontrada: " + id);
    }
}
