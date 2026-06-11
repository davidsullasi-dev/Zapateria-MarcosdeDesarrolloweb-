package com.example.zapatillas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.zapatillas.model.Producto;
import com.example.zapatillas.repository.ProductoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // GET TODOS
    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    // GET POR ID
    @GetMapping("/{id}")
    public Object buscarProducto(@PathVariable Long id) {

        Producto producto =
                productoRepository.findById(id)
                        .orElse(null);

        if (producto == null) {
            return "Producto no encontrado";
        }

        return producto;
    }

    // POST
    @PostMapping
    public Object guardarProducto(
            @Valid @RequestBody Producto producto,
            BindingResult result) {

        if (result.hasErrors()) {

            return result.getAllErrors()
                    .stream()
                    .map(error -> error.getDefaultMessage())
                    .toList();
        }

        if (productoRepository.existsByNombre(
                producto.getNombre())) {

            return List.of(
                "Ya existe un producto con ese nombre");
        }

        return productoRepository.save(producto);
    }

    // PUT
    @PutMapping("/{id}")
    public Object actualizarProducto(
            @PathVariable Long id,
            @RequestBody Producto nuevoProducto) {

        Producto producto =
                productoRepository.findById(id)
                        .orElse(null);

        if (producto == null) {
            return "Producto no encontrado";
        }

        producto.setNombre(
                nuevoProducto.getNombre());

        producto.setDescripcion(
                nuevoProducto.getDescripcion());

        producto.setPrecio(
                nuevoProducto.getPrecio());

        producto.setImagen(
                nuevoProducto.getImagen());

        return productoRepository.save(producto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public Object eliminarProducto(
            @PathVariable Long id) {

        if (!productoRepository.existsById(id)) {
            return "Producto no encontrado";
        }

        productoRepository.deleteById(id);

        return "Producto eliminado correctamente";
    }
    
}
