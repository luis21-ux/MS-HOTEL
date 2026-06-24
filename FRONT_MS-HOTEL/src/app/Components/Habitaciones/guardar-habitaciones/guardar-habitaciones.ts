import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import Swal from 'sweetalert2';

import { Servidor } from '../../../Servidor/servidor';
import { HabitacionesRequestDTO } from '../../../Entidad/habitaciones';

@Component({
  selector: 'app-guardar-habitaciones',
  standalone: true,
  imports: [
    FormsModule,
    RouterLink
  ],
  templateUrl: './guardar-habitaciones.html',
  styleUrl: './guardar-habitaciones.css',
})
export class GuardarHabitaciones {

  id?: number;

  habitacion: HabitacionesRequestDTO = {
    tipo: '',
    piso: 0
  };

  constructor(
    private service: Servidor,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit() {

    this.route.queryParams.subscribe(params => {

      if (params['id']) {

        this.id = Number(params['id']);

        this.service.buscarHabitacion(this.id)
          .subscribe(data => {

            this.habitacion = {
              tipo: data.tipo,
              piso: data.piso
            };

          });

      }

    });

  }

  guardar() {

    if (this.id) {

      this.service.editarHabitacion(
        this.id,
        this.habitacion
      ).subscribe({

        next: () => {

          Swal.fire(
            'Éxito',
            'Habitación actualizada correctamente',
            'success'
          );

          this.router.navigate(['/listar-habitaciones']);

        },

        error: () => {

          Swal.fire(
            'Error',
            'No se pudo actualizar la habitación',
            'error'
          );

        }

      });

    } else {

      this.service.guardarHabitacion(
        this.habitacion
      ).subscribe({

        next: () => {

          Swal.fire(
            'Éxito',
            'Habitación registrada correctamente',
            'success'
          );

          this.router.navigate(['/listar-habitaciones']);

        },

        error: () => {

          Swal.fire(
            'Error',
            'No se pudo registrar la habitación',
            'error'
          );

        }

      });

    }

  }

}
