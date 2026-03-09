import { Component, OnInit } from '@angular/core';
import { CartService } from '../../services/cart';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-cart',
  imports: [CommonModule, RouterLink],
  templateUrl: './cart.html',
  styleUrl: './cart.css',
})
export class CartComponent implements OnInit{

 cart:any

 constructor(private service:CartService){}

 ngOnInit(){

 const userId=localStorage.getItem("userId")
 
 if (userId == null) {
    // Redirect to login or show message
    alert("Please log in to add items to the cart.");
    // this.router.navigate(['/login']); // Optional: redirect
    return; // Exit function
  }

 this.service.getCart(JSON.parse(userId))
 .subscribe(res=>this.cart=res)

 }

}