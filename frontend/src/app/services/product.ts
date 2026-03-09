import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../env/env';

@Injectable({
  providedIn: 'root',
})
export class ProductService {
  constructor(private http: HttpClient) {
  }

  headers = new HttpHeaders({ "Authorization": `Bearer ${localStorage.getItem("token")}` });

  fetchProducts() {
    return this.http.get(environment.apiUrl + "/products", {headers: this.headers} );
  }

  getProductById(productId: number) {
    return this.http.get(environment.apiUrl + "/products/productId", {headers: this.headers} );
  }
}
