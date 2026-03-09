import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-register',
  imports: [FormsModule, CommonModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class RegisterComponent {

  user = {
    name: '',
    email: '',
    password: ''
  };

  constructor(private router: Router, private authService: AuthService) {}

  register(){

    this.authService.register(this.user)
      .subscribe({
        next: (res:any) => {

          alert("Registration successful");

          this.router.navigate(['/login']);
        },

        error: (err) => {

          alert("Registration failed");
          console.error(err);
        }
      });
  }

}