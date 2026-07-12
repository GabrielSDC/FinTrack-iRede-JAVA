package org.example.exception;

import java.util.InputMismatchException;

public class EntradaInvalidaException extends InputMismatchException {
    public EntradaInvalidaException() {
        super("Entrada Inválida");
    }

    public EntradaInvalidaException(String message) {
        super(message);
    }
}
