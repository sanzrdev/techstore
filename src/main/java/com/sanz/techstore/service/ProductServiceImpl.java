package com.sanz.techstore.service;

import com.sanz.techstore.dto.CreateProductRequest;
import com.sanz.techstore.dto.PageResponse;
import com.sanz.techstore.dto.ProductResponse;
import com.sanz.techstore.dto.UpdateProductRequest;
import com.sanz.techstore.entity.Product;
import com.sanz.techstore.exception.ProductAlreadyExistsException;
import com.sanz.techstore.exception.ProductNotFoundException;
import com.sanz.techstore.mapper.ProductMapper;
import com.sanz.techstore.repository.ProductRepository;
import com.sanz.techstore.util.PaginationValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse createProduct(CreateProductRequest request) {

        log.info("Creating product with name: {}", request.name());

        if(productRepository.existsByNameIgnoreCaseAndActiveTrue(request.name().trim())){
            log.warn("Product creation failed. Duplicate product name: {}", request.name());
            throw new ProductAlreadyExistsException(request.name());
        }

        //Create product
        Product product = productMapper.toEntity(request);
        Product savedProduct = productRepository.save(product);

        log.info("Product created succesfully with id: {}", savedProduct.getId());

        return productMapper.toResponse(savedProduct);
    }

    @Override
    public PageResponse<ProductResponse> getAllProducts(String name,int page, int size, String sortBy, String direction) {
        PaginationValidator.validate(page, size, sortBy, direction);

        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size,sort);

        Page<Product> productPage;
        if(name !=null && !name.isBlank()){
            productPage = productRepository.findByActiveTrueAndNameContainingIgnoreCase(name.trim(),pageable);
        }else {
            productPage = productRepository.findByActiveTrue(pageable);
        }

        List<ProductResponse> content = productPage.getContent()
                .stream()
                .map(productMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isLast()

        );
    }


    @Override
    public ProductResponse getProductById(Long id) {

        log.info("Searching product by id: {}", id);

        Product product = productRepository.findById(id).filter(Product::getActive).orElseThrow(() -> new ProductNotFoundException(id));

        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Long id, UpdateProductRequest request) {

        log.info("Updating product with id: {}",id);

        Product product = productRepository.findById(id).filter(Product::getActive).orElseThrow(() -> new ProductNotFoundException(id));

        if(!product.getName().equalsIgnoreCase(request.name().trim()) && productRepository.existsByNameIgnoreCaseAndActiveTrue(request.name().trim())){
            log.warn("Product update failed. Duplicate product name: {}", request.name());
            throw new ProductAlreadyExistsException(request.name());
        }

        productMapper.updateEntity(product,request);

        Product updateProduct = productRepository.save(product);

        log.info("Product update succesfully with id: {}",updateProduct.getId());

        return productMapper.toResponse(updateProduct);
    }

    @Override
    public void deleteProduct(Long id) {

        log.info("Soft deleting product with id: {}", id);

        Product product = productRepository.findById(id).filter(Product::getActive).orElseThrow(() -> new ProductNotFoundException(id));

        product.setActive(false);

        log.info("Product soft deleted successfully with id: {}", id);
        productRepository.save(product);
    }



}
