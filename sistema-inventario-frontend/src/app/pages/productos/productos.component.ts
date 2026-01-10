import { ProductoService } from '../../services/producto.service';
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Producto } from '../../models/producto.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-productos',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './productos.html',
  styleUrl: './productos.css',
})
export class ProductosComponent implements OnInit {
  
  // lista de productos
  listaProductos: Producto[] = [];
  cargando: boolean = true;

  // constructor: inyecta el servicio de productos
  constructor(
    private productoService: ProductoService,
    private cdr: ChangeDetectorRef // para detectar cambios en la lista de productos
  ) {}

  // ngOnInit: llama al método cargarProductos al inicializar el componente
  ngOnInit(): void {
    this.cargarProductos();
  }
  
  // cargarProductos: llama al servicio para obtener la lista de productos
  cargarProductos(): void {
    this.cargando = true;

    console.log('Llamando al servicio...');
    this.productoService.obtenerProductos().subscribe({
      next: (data) => {
        this.listaProductos = data;
        this.cargando = false;
        this.cdr.detectChanges(); // fuerza la detección de cambios
      },
      error: (err) => {
        console.error('Error al cargar productos', err);
        this.cargando = false;
        this.cdr.detectChanges(); // fuerza la detección de cambios
      }
    });
  }
}
