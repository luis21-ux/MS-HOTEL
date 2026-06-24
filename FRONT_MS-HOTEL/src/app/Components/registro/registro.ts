import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../Servidor/auth-service';
import Swal from 'sweetalert2';
import { Rol } from '../../Entidad/usuarios';


@Component({
  selector: 'app-registro',
  imports: [FormsModule],
  templateUrl: './registro.html',
  styleUrl: './registro.css',
})
export class Registro {

  constructor(
    private router: Router,
    private auth: AuthService
  ){}

  username='';
  password='';
  confirm='';

  registrar(){
    if(this.password !== this.confirm){
      Swal.fire('Error', 'Las contraseñas no coinciden', 'warning');
      return;
    }

    console.log(this.username,this.password)

    const usuario={
      username: this.username,
      password: this.password,
      role: Rol.USER
    };

    this.auth.registra(usuario).subscribe(()=>{
    this.router.navigate(['login']);
  });
  }

  login(){
    this.router.navigate(['login']);
  }
}
