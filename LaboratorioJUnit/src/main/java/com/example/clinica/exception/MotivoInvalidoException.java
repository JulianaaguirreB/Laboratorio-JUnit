package com.example.clinica.exception;

public class MotivoInvalidoException extends RuntimeException {

    public MotivoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
