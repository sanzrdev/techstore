package com.sanz.techstore.controller;

import com.sanz.techstore.client.InventoryClient;
import com.sanz.techstore.dto.*;
import com.sanz.techstore.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final InventoryClient inventoryClient;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request){
        ProductResponse product = productService.createProduct(request);
        return ApiResponse.success("Producto agregado correctamente ", product);
    }

    @GetMapping
    public ApiResponse<PageResponse<ProductResponse>> getAllProducts(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){
        PageResponse<ProductResponse> products = productService.getAllProducts(
                name,
                page,
                size,
                sortBy,
                direction
        );

        return ApiResponse.success("Productos obtenidos correctamente", products);
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponse> getProductById(@PathVariable Long id){
        ProductResponse product = productService.getProductById(id);
        return ApiResponse.success("Producto obtenido exitosamente",product);
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProductRequest request
            ){
        ProductResponse product = productService.updateProduct(id, request);

        return ApiResponse.success("Producto actualizado correctamente", product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    @GetMapping("/inventory/{id}")
    public InventoryResponse getInventory(@PathVariable Long id){
        return inventoryClient.getInventory(id);
    }
}
