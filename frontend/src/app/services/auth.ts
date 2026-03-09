import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../env/env';

@Injectable({providedIn:'root'})
export class AuthService {

  constructor(private http: HttpClient) { }
  
  apiUrl = "http://localhost:9100"

  login(data: any) {
    console.log('calling login backend ', data);
    
    return this.http.post(this.apiUrl + "/auth/login", data);
  }

  register(data:any){
    return this.http.post(this.apiUrl + "/auth/register", data);
  }

  saveToken(token:string){
    localStorage.setItem("token",token);
  }

  getToken(){
    return localStorage.getItem("token");
  }

  logout(){
    localStorage.removeItem("token");
  }

}