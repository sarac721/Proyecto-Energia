import { Routes } from '@angular/router';
import { Dashboard } from './pages/dashboard/dashboard';
import { Home } from './pages/home/home'
import { Login } from './pages/login/login'


export const routes: Routes = [

  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: Home },
  { path: 'dashboard', component: Dashboard }, // <-- Cambia 'reports' por 'dashboard'
  { path: 'login', component: Login },
  { path: '**', redirectTo: 'home' }
];
