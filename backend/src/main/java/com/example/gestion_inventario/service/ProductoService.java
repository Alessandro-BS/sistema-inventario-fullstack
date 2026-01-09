package com.example.gestion_inventario.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gestion_inventario.model.Producto;
import com.example.gestion_inventario.repository.ProductoRepository;

import org.springframework.transaction.annotation.Transactional;

@Service // Indica que esta clase contiene logica de negocio
public class ProductoService {

    @Autowired // Inyecta el repositorio
    private ProductoRepository productoRepository;

    // Obtener todos
    @Transactional(readOnly = true) // Optimiza la consulta a la BD
    public List<Producto> listarTodos() {
        return productoRepository.findAll(); // SQL: SELECT * FROM productos
    }

    // Guardar con regla de negocio
    @Transactional
    public Producto guardar(Producto producto) {
        // Ejemplo de regla de negocio: Validación de stock
        if (producto.getStockActual() < 0) {
            throw new RuntimeException("El stock no puede ser negativo");
        }
        return productoRepository.save(producto); // SQL: INSERT INTO productos () VALUES (?, ?, ?, ?, ?, ?)
    }

    // Eliminar
    @Transactional
    public void eliminar(Long id) {
        // Verificamos si existe antes de intentar borrar
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("No se puede eliminar: Producto no encontrado");
        }
        productoRepository.deleteById(id); // SQL: DELETE FROM productos WHERE id = ?
    }
}
