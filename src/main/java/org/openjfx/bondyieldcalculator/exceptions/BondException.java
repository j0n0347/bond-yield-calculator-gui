package org.openjfx.bondyieldcalculator.exceptions;

public class BondException extends Exception {
    public BondException(String message) {
        super(message);
    }
    public BondException(String message, Throwable cause) {
        super(message, cause);
    }
}
