package com.sanz.techstore.exception;

public class ProductAlreadyExistsException extends RuntimeException{
    public ProductAlreadyExistsException(String name) {
        super("Ya existe un producto con el nombre: " + name);
    }
}
