import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-navbar',
  imports: [CommonModule, RouterLink],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class NavbarComponent implements OnInit {

  isLoggedIn: boolean = false;

  constructor(private router: Router) {}

  ngOnInit() {
    this.checkLogin();
  }

  checkLogin() {
    const token = localStorage.getItem("token");
    this.isLoggedIn = !!token;
  }

  logout() {
    localStorage.removeItem("token");
    localStorage.removeItem("userId");
    this.router.navigate(['/login']);
    this.checkLogin();
  }

}