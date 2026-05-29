package service;

import com.sanz.techstore.dto.CreateProductRequest;
import com.sanz.techstore.dto.ProductResponse;
import com.sanz.techstore.entity.Product;
import com.sanz.techstore.mapper.ProductMapper;
import com.sanz.techstore.repository.ProductRepository;
import com.sanz.techstore.service.ProductService;
import com.sanz.techstore.service.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {


    @Mock
    private ProductRepository productRepository;
    @Mock
    private ProductMapper productMapper;
    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void shouldCreateProductSuccessfully() {
        CreateProductRequest request = new CreateProductRequest(
                "Laptop",
                "Laptop gaming",
                BigDecimal.valueOf(20000),
                10
        );

        Product product = Product.builder()
                .name("Laptop")
                .build();

        Product saved = Product.builder()
                .id(1L)
                .name("Laptop")
                .build();

        ProductResponse response = new ProductResponse(
                1L,
                "Laptop",
                "Laptop gaming",
                BigDecimal.valueOf(20000),
                10, LocalDateTime.now());

        when(productMapper.toEntity(request)).thenReturn(product);

        when(productRepository.save(product)).thenReturn(saved);

        when(productMapper.toResponse(saved)).thenReturn(response);

        ProductResponse result = productService.createProduct(request);

        assertNotNull(result);
        assertEquals(1L,result.id());
        assertEquals("Laptop", result.name());

    }
}
