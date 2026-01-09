package com.example.gestion_inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_inventario.model.Producto;
// import com.example.gestion_inventario.repository.ProductoRepository;
import com.example.gestion_inventario.service.ProductoService;

@RestController // Indica que esta clase manejará peticiones REST (JSON)
@RequestMapping("/api/productos") // La URL base para este controlador
@CrossOrigin(origins = "http://localhost:4200") // Permite que Angular se conecte
public class ProductoController {

    /*
     * Repository
     * 
     * @Autowired // Inyecta el repositorio
     * private ProductoRepository productoRepository;
     * 
     * // 1. Obtener todos los productos
     * 
     * @GetMapping // Atiende peticiones GET a /api/productos
     * public List<Producto> listarProductos() {
     * return productoRepository.findAll(); // SQL: SELECT * FROM productos
     * }
     * 
     * // 2. Obtener un producto por ID
     * 
     * @GetMapping("/{id}")
     * public Producto obtenerPorId(@PathVariable long id) {
     * return productoRepository.findById(id) // SQL: SELECT * FROM productos WHERE
     * id = ?
     * .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " +
     * id));
     * }
     * 
     * // 3. Crear un nuevo producto
     * 
     * @PostMapping // Atiende peticiones POST a /api/productos
     * public Producto guardarProducto(@RequestBody Producto producto) {
     * return productoRepository.save(producto); // SQL: INSERT INTO productos ()
     * VALUES (?, ?, ?, ?, ?, ?)
     * }
     */

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public List<Producto> listar() {
        return productoService.listarTodos(); // SQL: SELECT * FROM productos
    }

    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoService.guardar(producto); // SQL: INSERT INTO productos () VALUES (?, ?, ?, ?, ?, ?)
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        productoService.eliminar(id); // SQL: DELETE FROM productos WHERE id = ?
    }
}
