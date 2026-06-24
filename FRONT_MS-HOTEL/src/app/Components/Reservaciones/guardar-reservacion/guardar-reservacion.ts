import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';

import { Servidor } from '../../../Servidor/servidor';
import { HuespedesResponse } from '../../../Entidad/huespedes';
import { HabitacionesResponseDTO } from '../../../Entidad/habitaciones';
import { ReservacionRequestDTO } from '../../../Entidad/reservaciones';

@Component({
  selector: 'app-guardar-reservacion',
  standalone: true,
  imports: [
    FormsModule,
    CommonModule
  ],
  templateUrl: './guardar-reservacion.html',
  styleUrl: './guardar-reservacion.css'
})
export class GuardarReservacion {

  constructor(
    private service: Servidor,
    private router: Router
  ) {}

  huespedes: HuespedesResponse[] = [];
  habitaciones: HabitacionesResponseDTO[] = [];

  reservacion: ReservacionRequestDTO = {
    huespedId: 0,
    habitacionId: [],
    fechaInicio: '',
    fechaFinal: ''
  };

  ngOnInit() {

    this.service.listarHuespedesActivos().subscribe(data => {
      this.huespedes = data;
    });

    this.service.listarHabitacion().subscribe(data => {
      this.habitaciones = data.filter(h => h.estado === 'DISPONIBLE');
    });

  }

  seleccionarHabitacion(event: any, id: number) {

    if (event.target.checked) {
      this.reservacion.habitacionId.push(id);
    } else {
      this.reservacion.habitacionId =
        this.reservacion.habitacionId.filter(h => h !== id);
    }

  }

  guardar() {

    if (
      this.reservacion.huespedId === 0 ||
      this.reservacion.habitacionId.length === 0 ||
      !this.reservacion.fechaInicio ||
      !this.reservacion.fechaFinal
    ) {
      Swal.fire('Campos incompletos', '', 'warning');
      return;
    }

    // 🔥 PAYLOAD CORRECTO (SIN CONVERSIÓN)
    const payload = {
  huespedId: Number(this.reservacion.huespedId),
  habitacionId: [...this.reservacion.habitacionId],

  fechaInicio: this.convertirFecha(this.reservacion.fechaInicio),
  fechaFinal: this.convertirFecha(this.reservacion.fechaFinal)
};

    console.log('PAYLOAD FINAL >>>', payload);

    this.service.crearReservacion(payload).subscribe({

      next: () => {
        Swal.fire('Éxito', 'Reservación creada correctamente', 'success');
        this.router.navigate(['/listar-reservacion']);
      },

      error: (err) => {
        console.log('ERROR BACKEND:', err);
        Swal.fire('Error', 'No se pudo crear la reservación', 'error');
      }

    });

  }

  convertirFecha(fecha: string): string {
  return fecha + ':00';
}

}