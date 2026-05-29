package com.sanz.techstore.util;

import com.sanz.techstore.exception.InvalidPaginationException;

import java.util.Set;

public class PaginationValidator {

    private static final int MAX_PAGE_SIZE = 100;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "id",
            "name",
            "price",
            "stock",
            "createdAt"
    );

    public PaginationValidator() {
    }

    public static void validate(int page, int size, String sortBy, String direction){
        if(page < 0){
            throw new InvalidPaginationException("El número de página no puede ser negativo");
        }

        if(size < 1 || size > MAX_PAGE_SIZE){
            throw new InvalidPaginationException("El tamaño de la página debe estar entre 1 y 100");
        }

        if(!direction.equalsIgnoreCase("asc") && !direction.equalsIgnoreCase("desc")){
            throw new InvalidPaginationException("la direcció debe ser asc o desc");
        }

        if(!ALLOWED_SORT_FIELDS.contains(sortBy)){
            throw new InvalidPaginationException("Campo de ordenamiento no permitido: " + sortBy);
        }
    }
}
