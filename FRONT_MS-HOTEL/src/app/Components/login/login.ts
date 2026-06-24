import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';
import { AuthService } from '../../Servidor/auth-service';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {

  constructor(
    private router:Router,
    private auth:AuthService
  ){}

  username='';
  password='';

  login() {

  if (!this.username || !this.password) {
    Swal.fire('Error', 'Captura usuario y contraseña', 'warning');
    return;
  }

  this.auth.login(this.username, this.password).subscribe({
    next: () => {
      this.auth.saveSession(this.username, this.password);
      localStorage.setItem('username', this.username);
      this.router.navigate(['listar-huespedes']);
    },
    error: () => {
      Swal.fire('Error', 'Credenciales incorrectas', 'error');
    }
  });
}

  registro(){
    this.router.navigate(['registro']);
  }
}
