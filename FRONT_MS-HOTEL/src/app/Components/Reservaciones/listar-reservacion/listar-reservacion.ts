import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import Swal from 'sweetalert2';

import { Servidor } from '../../../Servidor/servidor';
import { ReservacionesResponseDTO } from '../../../Entidad/reservaciones';

@Component({
  selector: 'app-listar-reservacion',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './listar-reservacion.html',
  styleUrl: './listar-reservacion.css',
})
export class ListarReservacion implements OnInit {

  reservaciones: ReservacionesResponseDTO[] = [];
  loading = false;

  constructor(private service: Servidor) {}

  ngOnInit(): void {
    this.cargarReservaciones();
  }

  cargarReservaciones(): void {
    this.loading = true;

    this.service.listarReservaciones().subscribe({
      next: (data) => {
        this.reservaciones = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
        Swal.fire('Error', 'No se pudieron cargar las reservaciones', 'error');
      }
    });
  }

  procesar(id: number) {
    this.service.procesarReservacion(id).subscribe(() => this.cargarReservaciones());
  }

  pagar(id: number) {
    this.service.pagarReservacion(id).subscribe(() => this.cargarReservaciones());
  }

  cancelar(id: number) {
    this.service.cancelarReservacion(id).subscribe(() => this.cargarReservaciones());
  }

  calcularDias(inicio: string, fin: string): number {
  const f1 = new Date(inicio);
  const f2 = new Date(fin);

  return Math.ceil((f2.getTime() - f1.getTime()) / (1000 * 60 * 60 * 24));
}
  calcularTotalReserva(r: any): number {

  if (!r.detalles) return 0;

  let total = 0;

  r.detalles.forEach((d: any) => {

    const dias = this.calcularDias(d.fechaInicio, d.fechaFinal);

    total += dias * d.habitacion.precioNoche;

  });

  return total;
}

totalReserva(r: any): number {

  if (!r.detalles) return 0;

  const dias = this.calcularDias(
    r.detalles[0].fechaInicio,
    r.detalles[0].fechaFinal
  );

  let totalNoche = 0;

  r.detalles.forEach((d: any) => {
    totalNoche += d.habitacion.precioNoche;
  });

  return totalNoche * dias;
}
}