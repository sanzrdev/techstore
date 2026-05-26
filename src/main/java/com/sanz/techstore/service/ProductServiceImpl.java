package com.sanz.techstore.service;

import com.sanz.techstore.dto.CreateProductRequest;
import com.sanz.techstore.dto.ProductResponse;
import com.sanz.techstore.dto.UpdateProductRequest;
import com.sanz.techstore.entity.Product;
import com.sanz.techstore.exception.ProductNotFoundException;
import com.sanz.techstore.mapper.ProductMapper;
import com.sanz.techstore.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse createProduct(CreateProductRequest request) {

        //Create product
        Product product = productMapper.toEntity(request);
        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    @Override
    public List<ProductResponse> getAllProduct() {
       return productRepository.findByActiveTrue().stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id).filter(Product::getActive).orElseThrow(() -> new ProductNotFoundException(id));

        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id).filter(Product::getActive).orElseThrow(() -> new ProductNotFoundException(id));

        productMapper.updateEntity(product,request);

        Product updateProduct = productRepository.save(product);

        return productMapper.toResponse(updateProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id).filter(Product::getActive).orElseThrow(() -> new ProductNotFoundException(id));

        product.setActive(false);
        product.setUpdatedAt(LocalDateTime.now());

        productRepository.save(product);
    }



}
