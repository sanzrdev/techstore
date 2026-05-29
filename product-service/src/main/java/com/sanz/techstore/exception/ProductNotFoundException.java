package com.sanz.techstore.exception;

public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException(Long id){
        super("Producto no encontrado con ID " + id);
    }
}

