import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../env/env';

@Injectable({ providedIn: 'root' })
export class OrderService {

  constructor(private http: HttpClient) { }

  checkout(userId: number) {

    return this.http.post(
      environment.apiUrl + "/orders/checkout/" + userId, {});

  }

  getOrder(orderId: number) {
    return this.http.get(
      environment.apiUrl + "/orders/" + orderId, {});
  }

}