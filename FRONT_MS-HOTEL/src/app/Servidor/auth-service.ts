import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Usuarios } from '../Entidad/usuarios';


@Injectable({
  providedIn: 'root'
})
export class AuthService {

  constructor(private http: HttpClient) {}

  url = 'http://localhost:9999/';

  
  registra(usuario: Usuarios) {
    return this.http.post(this.url + 'login/registro', usuario);
  }


  login(username: string, password: string) {

    const headers = new HttpHeaders({
      Authorization: 'Basic ' + btoa(username + ':' + password)
    });
    console.log(username, password);
    console.log(headers);
    return this.http.get(this.url + 'huespedes', { headers });
  }

  
  saveSession(username: string, password: string) {
    const token = btoa(username + ':' + password);
    localStorage.setItem('auth', token);
  }


  getAuthHeader() {
    const token = localStorage.getItem('auth');

    return {
      
      Authorization: 'Basic ' + token
      
    };
  }

  isLogged(): boolean {
    return localStorage.getItem('auth') !== null;
  }

 
  logout() {
    localStorage.removeItem('auth');
    localStorage.clear();
  }
}