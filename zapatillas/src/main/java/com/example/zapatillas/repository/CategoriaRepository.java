package com.example.zapatillas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.zapatillas.model.Categoria;

public interface CategoriaRepository
        extends JpaRepository<Categoria, Long> {

}
