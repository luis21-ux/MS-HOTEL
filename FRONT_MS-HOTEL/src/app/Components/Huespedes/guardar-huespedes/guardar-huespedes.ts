import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import Swal from 'sweetalert2';

import { Servidor } from '../../../Servidor/servidor';
import { HuespedRequest } from '../../../Entidad/huespedes';

@Component({
  selector: 'app-guardar-huespedes',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './guardar-huespedes.html',
  styleUrl: './guardar-huespedes.css'
})
export class GuardarHuespedes {

  constructor(
    private service: Servidor,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  huesped: HuespedRequest = {
    nombre: '',
    email: '',
    edad: 0,
    telefono: '',
    tipoIdentificacion: ''
  };

  id?: number;

  guardar() {

  if (this.id) {

    this.service.editarHuesped(this.id, this.huesped)
      .subscribe({
        next: () => {

          Swal.fire(
            'Éxito',
            'Huésped actualizado correctamente',
            'success'
          );

          this.router.navigate(['/listar-huespedes']);
        }
      });

  } else {

    this.service.guardarHuesped(this.huesped)
      .subscribe({
        next: () => {

          Swal.fire(
            'Éxito',
            'Huésped registrado correctamente',
            'success'
          );

          this.router.navigate(['/listar-huespedes']);
        }
      });

  }

}
  ngOnInit() {

  this.route.queryParams.subscribe(params => {

    if (params['id']) {

      this.id = Number(params['id']);

      this.service.buscarHuesped(this.id).subscribe(data => {

        this.huesped = {
          nombre: data.nombre,
          email: data.email,
          edad: data.edad,
          telefono: data.telefono,
          tipoIdentificacion: data.tipoIdentificacion
        };

      });

    }

  });

}

}