package com.ss15_01;

public class InvalidDiscountException
        extends RuntimeException {

    public InvalidDiscountException(String message) {
        super(message);
    }
}