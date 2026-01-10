import { Component } from '@angular/core';
import { Producto } from '../../../models/producto.model';
import { ProductoService } from '../../../services/producto.service';

@Component({
  selector: 'app-inventario-lista',
  imports: [],
  templateUrl: './inventario-lista.html',
  styleUrl: './inventario-lista.css',
})
export class InventarioLista {
  productos: Producto[] = [];

  constructor(private productoService: ProductoService) {}

  ngOnInit(): void {
    this.obtenerProductos();
  }

  obtenerProductos(): void {
    this.productoService.obtenerProductos().subscribe({
      next: (data) => this.productos = data,
      error: (err) => console.error('Error al cargar inventario', err)
    });
  }

  editarProducto(id:number) {
    console.log('Navegar a editar producto:', id);
    // Próximo paso: router.navigate(['/admin/inventario/editar', id]);
  }

  eliminarProducto(id:number) {
    if(confirm('¿Estás seguro de eliminar este producto?')) {
      console.log('Llamar al servicio para eliminar', id);
      // Aquí se conectará con DELETE de Spring Boot después
    }
  }
}
