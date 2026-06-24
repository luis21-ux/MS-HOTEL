import { GuardarHabitaciones } from './../guardar-habitaciones/guardar-habitaciones';
import { Component } from '@angular/core';
import { Servidor } from '../../../Servidor/servidor';
import { Router } from '@angular/router';
import { HabitacionesResponseDTO } from '../../../Entidad/habitaciones';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-listar-habitaciones',
  imports: [FormsModule, CommonModule],
  templateUrl: './listar-habitaciones.html',
  styleUrl: './listar-habitaciones.css',
})
export class ListarHabitaciones {

  constructor(
    private service: Servidor,
    private router: Router
  ){}
  habitaciones: HabitacionesResponseDTO[] = [];

ngOnInit() {
  this.service.listarHabitacion().subscribe(data => {
    this.habitaciones = data;
  });
}

editar(id: number) {
  this.router.navigate(['/guardar-habitaciones'], { queryParams: { id } });
}

cambiarEstado(h: HabitacionesResponseDTO) {

  if (h.estado === 'DISPONIBLE') {

    this.service.ocupadaHabitacion(h.id).subscribe(() => {
      this.ngOnInit();
    });

  } else if (h.estado === 'OCUPADA') {

    this.service.mantenimientoHabitacion(h.id).subscribe(() => {
      this.ngOnInit();
    });

  } else if (h.estado === 'MANTENIMIENTO') {

    this.service.disponibleHabitacion(h.id).subscribe(() => {
      this.ngOnInit();
    });

  }
}
guardarHabitaciones(){
  this.router.navigate(['guardar-habitaciones'])
}
}
