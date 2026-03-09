import { Component, OnInit } from '@angular/core';
import { CartService } from '../../services/cart';
import { CommonModule } from '@angular/common';
import { ProductService } from '../../services/product';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-products',
  imports: [CommonModule, RouterLink],
  templateUrl: './products.html',
  styleUrl: './products.css',
})
export class ProductListComponent implements OnInit{

  products:any = [];

  constructor(private cart: CartService, private productService: ProductService) { }
  
  ngOnInit(): void {
    this.productService.fetchProducts().subscribe({
      next: (products) => {
        console.log('inside proucts ', products);
        this.products = products
      },
      error: (e) => {
        console.log('error occured ', e);
      }
    }
    )

  }

 addToCart(product:any){

  const userId = localStorage.getItem("userId")
   console.log('inside addto cart ', userId);
   
  // 1. Check if user is logged in
  if (userId == null) {
    // Redirect to login or show message
    alert("Please log in to add items to the cart.");
    // this.router.navigate(['/login']); // Optional: redirect
    return; // Exit function
  }
   
 this.cart.addToCart(JSON.parse(userId), product.id, 1, product.name, product.price)
 .subscribe()

 }

}