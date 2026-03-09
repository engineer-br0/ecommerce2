import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../env/env';

@Injectable({providedIn:'root'})
export class CartService{

constructor(private http:HttpClient){}
  token = localStorage.getItem("token");
  headers = new HttpHeaders({
    "Authorization": `Bearer ${this.token}`
  })
addToCart(userId:number,productId:number,quantity:number, name: string, price: number){
console.log('calling addtocart backend ', productId, quantity, userId, name, price);

return this.http.post(
  environment.apiUrl + "/cart/add",
{userId, productId, quantity, name, price}, {headers: this.headers});

}

getCart(userId:number){
return this.http.get(environment.apiUrl + "/cart/"+userId, {headers: this.headers});
}

}