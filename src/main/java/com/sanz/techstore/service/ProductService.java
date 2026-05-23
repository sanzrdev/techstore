package com.sanz.techstore.service;

import com.sanz.techstore.dto.CreateProductRequest;
import com.sanz.techstore.dto.ProductResponse;

public interface ProductService {

    ProductResponse createProduct(CreateProductRequest request);
}
