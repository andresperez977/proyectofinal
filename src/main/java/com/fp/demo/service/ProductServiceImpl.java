package com.fp.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fp.demo.domain.Producto;
import com.fp.demo.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Producto> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Producto getProduct(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public Producto saveProduct(Producto producto) {
        return productRepository.save(producto);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}