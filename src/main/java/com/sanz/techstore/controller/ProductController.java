package com.sanz.techstore.controller;

import com.sanz.techstore.dto.ApiResponse;
import com.sanz.techstore.dto.CreateProductRequest;
import com.sanz.techstore.dto.ProductResponse;
import com.sanz.techstore.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request){
        ProductResponse product = productService.createProduct(request);
        return ApiResponse.success("Producto agregado correctamente ", product);
    }
}
