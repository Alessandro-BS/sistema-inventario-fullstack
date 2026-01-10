export interface Producto {
    id?: number; // "?" significa que es opcional (al crear uno nuevo no tiene ID)
    nombre: string;
    descripcion: string;
    precio: number;
    stockActual: number;
    stockMinimo: number;
    imagenUrl: string;
}