import { ProductoService } from './../../services/producto.service';
import { Component, OnInit } from '@angular/core';
import { Producto } from '../../models/producto.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-productos',
  imports: [CommonModule],
  templateUrl: './productos.html',
  styleUrl: './productos.css',
})
export class Productos implements OnInit {
  
  // lista de productos
  listaProductos: Producto[] = [];

  // constructor: inyecta el servicio de productos
  constructor(private productoService: ProductoService) {}

  // ngOnInit: llama al método cargarProductos al inicializar el componente
  ngOnInit(): void {
    this.cargarProductos();
  }
  
  // cargarProductos: llama al servicio para obtener la lista de productos
  cargarProductos(): void {
    this.productoService.obtenerProductos().subscribe({
      next: (data) => {
        this.listaProductos = data;
      },
      error: (err) => console.error('Error al cargar productos', err)
    });
  }
}
