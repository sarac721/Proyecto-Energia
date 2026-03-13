import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login';
import { authGuard } from './guards/auth-guard';
import { RegisterComponent } from './components/register/register';
import { DashboardComponent } from './components/dashboard/dashboard';

export const routes: Routes = [
    {path: '', redirectTo: 'login' , pathMatch: 'full'},
    {path: 'login', component:  LoginComponent},
    {path: 'register', component: RegisterComponent},

    {
    path: 'dashboard',
    component: DashboardComponent,
    // canActivate: [authGuard]
  },

  { path: '**', redirectTo: 'login' }
];
