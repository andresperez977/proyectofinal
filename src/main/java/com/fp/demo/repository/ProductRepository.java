package com.fp.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fp.demo.domain.Producto;

public interface ProductRepository extends JpaRepository<Producto, Long> {

}
