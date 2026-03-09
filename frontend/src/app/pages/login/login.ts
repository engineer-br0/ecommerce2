import { Component } from '@angular/core';
import { AuthService } from '../../services/auth';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';


@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class LoginComponent{

email='';
password='';

constructor(private auth:AuthService,private router:Router){}

login(){

this.auth.login({
email:this.email,
password:this.password
}).subscribe((res:any)=>{
console.log('inside login ', res);

this.auth.saveToken(res.token);

localStorage.setItem("userId",res.id);

this.router.navigate(['/products']);

});

}

}