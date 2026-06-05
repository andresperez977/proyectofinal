package com.fp.demo;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.fp.demo.domain.Producto;
import com.fp.demo.repository.ProductRepository;
import com.fp.demo.service.ProductServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void testGetProduct() {

        Producto producto = new Producto();

        producto.setName("Real Madrid");

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(producto));

        Producto result =
                productService.getProduct(1L);

        assertEquals("Real Madrid", result.getName());
    }

    @Test
    void testSaveProduct() {

        Producto producto = new Producto();

        producto.setName("Barcelona");

        when(productRepository.save(producto))
                .thenReturn(producto);

        Producto saved =
                productService.saveProduct(producto);

        assertNotNull(saved);
    }

    @Test
    void testDeleteProduct() {

        productService.deleteProduct(1L);

        verify(productRepository, times(1))
                .deleteById(1L);
    }
}
