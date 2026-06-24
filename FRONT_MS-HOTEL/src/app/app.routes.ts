import { Component } from '@angular/core';
import { Routes } from '@angular/router';
import { Landing } from './Components/landing/landing';
import { Login } from './Components/login/login';
import { Registro } from './Components/registro/registro';
import { ListarHabitaciones } from './Components/Habitaciones/listar-habitaciones/listar-habitaciones';
import { GuardarHabitaciones } from './Components/Habitaciones/guardar-habitaciones/guardar-habitaciones';
import { ListarHuespedes } from './Components/Huespedes/listar-huespedes/listar-huespedes';
import { GuardarHuespedes } from './Components/Huespedes/guardar-huespedes/guardar-huespedes';
import { authGuard } from './Guards/auth-guard';
import { ListarReservacion } from './Components/Reservaciones/listar-reservacion/listar-reservacion';
import { GuardarReservacion } from './Components/Reservaciones/guardar-reservacion/guardar-reservacion';

export const routes: Routes = [

    {
    path:'',
    component: Landing,
    },
    {
        path: 'login',
        component: Login
    },
    {
        path: 'registro',
        component: Registro
    },

    //huespedes
    {
        path: 'listar-huespedes',
        component: ListarHuespedes
    },
    {
        path: 'guardar-huespedes',
        component: GuardarHuespedes,
        canActivate: [authGuard]
    },

    //habitaciones
    {
        path:'listar-habitaciones',
        component: ListarHabitaciones,
        canActivate:[authGuard]
    },
    {
        path:'guardar-habitaciones',
        component: GuardarHabitaciones,
        canActivate: [authGuard]
    },
    //ordenes
    {
        path: 'listar-reservacion',
        component: ListarReservacion,
        canActivate: [authGuard]
    },
    {
        path: 'guardar-reservacion',
        component: GuardarReservacion,
        canActivate: [authGuard]
    }
];
