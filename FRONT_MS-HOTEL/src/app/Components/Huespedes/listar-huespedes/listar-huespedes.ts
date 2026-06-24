import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { Servidor } from '../../../Servidor/servidor';
import { HuespedesResponse } from '../../../Entidad/huespedes';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-listar-huespedes',
  imports: [FormsModule, CommonModule],
  templateUrl: './listar-huespedes.html',
  styleUrl: './listar-huespedes.css',
})
export class ListarHuespedes {

  huespedes: HuespedesResponse[] = [];

  constructor(
    private service: Servidor,
    private router: Router
  ){}

ngOnInit() {
  this.service.listarHuespedes().subscribe(data => {
    this.huespedes = data;
  });
}

editar(id: number) {
  this.router.navigate(['/guardar-huespedes'], { queryParams: { id } });
}

nuevoHuesped() {
  this.router.navigate(['/guardar-huespedes']);
}

eliminar(id: number) {
  this.service.eliminarHuesped(id).subscribe(() => {
    this.ngOnInit(); 
  });
}
}
