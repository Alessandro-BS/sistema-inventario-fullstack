package com.example.gestion_inventario.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity // Le dice a JPA que esta clase es una tabla de la DB (JPA)
@Data // Genera los getters y setters (Lombok)
public class Producto {

    @Id // Indica que es la llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Indica que se genera automaticamente
    private Long id; // Indica el id del producto

    private String nombre; // Indica el nombre del producto

    private String descripcion; // Indica la descripcion del producto

    private Double precio; // Indica el precio del producto

    private Integer stockActual; // Indica el stock actual del producto

    private Integer stockMinimo; // Indica el stock minimo del producto

    private String imagenUrl; // Guardaremos el link de la imagen del producto
}
