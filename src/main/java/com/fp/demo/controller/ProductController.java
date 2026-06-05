package com.fp.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fp.demo.domain.Producto;
import com.fp.demo.service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Producto> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Producto getProduct(@PathVariable Long id) {
        return productService.getProduct(id);
    }

    @PostMapping
    public Producto createProduct(@RequestBody Producto producto) {
        return productService.saveProduct(producto);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
