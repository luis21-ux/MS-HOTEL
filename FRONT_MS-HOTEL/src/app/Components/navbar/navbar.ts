import { Component } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../Servidor/auth-service';
import { Login } from '../login/login';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class Navbar {

  constructor(
    private router: Router,
    public auth: AuthService
  ) { }

  logout() {
    this.auth.logout();
    this.router.navigate(['login']);
  }

  get username() {
    return localStorage.getItem('username');
  }
}
