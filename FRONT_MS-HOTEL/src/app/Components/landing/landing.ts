
import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-landing',
  imports: [],
  templateUrl: './landing.html',
  styleUrl: './landing.css',
})
export class Landing {

  constructor(
    private router:Router
  ){}

  login(){
    this.router.navigate(['login']);
  }

  registro(){
    this.router.navigate(['registro']);
  }

}
