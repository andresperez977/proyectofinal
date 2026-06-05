package com.fp.demo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.fp.demo.domain.Producto;
import com.fp.demo.repository.ProductRepository;

@DataJpaTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testSaveProduct() {

        Producto producto = new Producto();

        producto.setName("Camiseta Real Madrid");
        producto.setDescription("Primera equipacion");
        producto.setPrice(89.99);
        producto.setStock(10);
        producto.setCategory("Local");
        producto.setBrand("Adidas");
        producto.setTeam("Real Madrid");
        producto.setSeason("2024/2025");
        producto.setSize("L");

        Producto savedProduct =
                productRepository.save(producto);

        assertNotNull(savedProduct.getId());
        assertEquals(
                "Camiseta Real Madrid",
                savedProduct.getName());
    }

    @Test
    void testFindProductById() {

        Producto producto = new Producto();

        producto.setName("Camiseta Barcelona");

        Producto saved =
                productRepository.save(producto);

        Optional<Producto> result =
                productRepository.findById(saved.getId());

        assertTrue(result.isPresent());
    }

    @Test
    void testFindAllProducts() {

        Producto p1 = new Producto();
        p1.setName("Madrid");

        Producto p2 = new Producto();
        p2.setName("Barcelona");

        productRepository.save(p1);
        productRepository.save(p2);

        List<Producto> productos =
                productRepository.findAll();

        assertFalse(productos.isEmpty());
    }

    @Test
    void testUpdateProduct() {

        Producto producto = new Producto();

        producto.setName("Camiseta PSG");

        Producto saved =
                productRepository.save(producto);

        saved.setName("Camiseta PSG 2025");

        Producto updated =
                productRepository.save(saved);

        assertEquals(
                "Camiseta PSG 2025",
                updated.getName());
    }

    @Test
    void testDeleteProduct() {

        Producto producto = new Producto();

        producto.setName("Eliminar");

        Producto saved =
                productRepository.save(producto);

        productRepository.deleteById(saved.getId());

        Optional<Producto> result =
                productRepository.findById(saved.getId());

        assertFalse(result.isPresent());
    }
}
