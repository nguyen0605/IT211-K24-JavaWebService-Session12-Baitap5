package com.example.bt5.service;

import com.example.bt5.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void getAllProducts_ReturnNonEmptyList() {
        List<Product> products = productService.getAllProducts();
        assertFalse(products.isEmpty());
    }

    @Test
    void getProductById_Found() {
        Product product = productService.getProductById(1L);
        assertNotNull(product);
        assertEquals(1L, product.getId());
        assertEquals("Laptop", product.getName());
    }

    @Test
    void getProductById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> productService.getProductById(999L));
    }

    @Test
    void addProduct_Success() {
        Product newProduct = new Product(null, "Keyboard", 500000.0, 20);
        Product saved = productService.addProduct(newProduct);
        assertNotNull(saved.getId());
        assertEquals("Keyboard", saved.getName());
    }

    @Test
    void updateProduct_Success() {
        Product updated = new Product(null, "Laptop Pro", 18000000.0, 5);
        Product result = productService.updateProduct(1L, updated);
        assertEquals(1L, result.getId());
        assertEquals("Laptop Pro", result.getName());
    }

    @Test
    void updateProduct_NotFound_ThrowException() {
        Product updated = new Product(null, "Unknown", 100.0, 1);
        assertThrows(RuntimeException.class, () -> productService.updateProduct(999L, updated));
    }
}
