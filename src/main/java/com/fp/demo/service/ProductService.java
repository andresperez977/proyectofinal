package com.fp.demo.service;

import java.util.List;
import com.fp.demo.domain.Producto;

public interface ProductService {

    List<Producto> getAllProducts();

    Producto getProduct(Long id);

    Producto saveProduct(Producto producto);

    void deleteProduct(Long id);
}
