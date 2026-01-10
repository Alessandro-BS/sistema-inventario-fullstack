import { Routes } from '@angular/router';
import { PublicLayout } from './layouts/public-layout/public-layout';
import { Inicio } from './pages/inicio/inicio';
import { ProductosComponent } from './pages/productos/productos.component';
import { Login } from './pages/login/login';
import { AdminLayout } from './layouts/admin-layout/admin-layout';
import { Dashboard } from './pages/admin/dashboard/dashboard';
import { InventarioLista } from './pages/admin/inventario-lista/inventario-lista';

export const routes: Routes = [
    
    // RUTAS PÚBLICAS: Comparten el mismo Navbar y Footer
    {
        path: '',
        component: PublicLayout,
        children: [
            { path: '', redirectTo: 'inicio', pathMatch: 'full' },
            { path: 'inicio', component: Inicio },
            { path: 'productos', component: ProductosComponent },
        ]
    },

    // RUTA DE LOGIN: Página limpia, sin menús
    { path: 'login', component: Login },

    // RUTAS PRIVADAS: Sidebar de Administrador
    {
        path: 'admin',
        component: AdminLayout,
        children: [
            { path: 'dashboard', component: Dashboard }, 
            { path: 'inventario', component: InventarioLista},
        ]
    },

    // PÁGINAS NO ENCONTRADAS
    { path: '**', redirectTo: 'inicio' }
];
