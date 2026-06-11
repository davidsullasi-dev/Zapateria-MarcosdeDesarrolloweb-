package com.example.zapatillas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.zapatillas.model.Producto;

public interface ProductoRepository
        extends JpaRepository<Producto, Long> {

    boolean existsByNombre(String nombre);
}
