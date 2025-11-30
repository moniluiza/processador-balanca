package com.processador_pesagem.exception;

public class MissingAttributeException extends Exception {
    public MissingAttributeException(String attributes) {
        super("The following attributes were not found: " + attributes);
    }
}
