package com.ananya.ecommerceapp.service;
import com.ananya.ecommerceapp.entity.Product;
import com.ananya.ecommerceapp.repository.ProductRepository;
import com.ananya.ecommerceapp.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private ProductService productService;
    private Product product;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setDescription("A good laptop");
        product.setPrice(BigDecimal.valueOf(75000));
        product.setStock(5);
    }
    @Test
    void testCreateProduct() {
        when(productRepository.save(product)).thenReturn(product);
        Product saved = productService.create(product);
        assertNotNull(saved);
        assertEquals("Laptop", saved.getName());
        verify(productRepository, times(1)).save(product);
    }
    @Test
    void testGetProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        Optional<Product> result = productService.get(1L);
        assertTrue(result.isPresent());
        assertEquals("Laptop", result.get().getName());
        verify(productRepository, times(1)).findById(1L);
    }
    @Test
    void testListProducts() {
        when(productRepository.findAll()).thenReturn(List.of(product));
        List<Product> products = productService.list();
        assertEquals(1, products.size());
        verify(productRepository, times(1)).findAll();
    }
    @Test
    void testDeleteProduct() {
        doNothing().when(productRepository).deleteById(1L);
        productService.delete(1L);
        verify(productRepository, times(1)).deleteById(1L);
    }
}
