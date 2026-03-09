import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../env/env';

@Injectable({providedIn:'root'})
export class PaymentService{

constructor(private http:HttpClient){}

pay(orderId:number,amount:number,method:string, userId:number){

return this.http.post(environment.apiUrl+"/payments",{
orderId,
amount,
method,
userId
});

}

}