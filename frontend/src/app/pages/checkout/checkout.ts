import { Component, OnInit } from '@angular/core';
import { OrderService } from '../../services/order';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { CartService } from '../../services/cart';

@Component({
  selector: 'app-checkout',
  imports: [CommonModule, RouterLink],
  templateUrl: './checkout.html',
  styleUrl: './checkout.css',
})
export class CheckoutComponent implements OnInit {

  cart:any
  total:number = 0
  loading: boolean = false
  userId: any;

  constructor(
    private cartService:CartService,
    private orderService:OrderService,
    private router:Router
  ){}

  ngOnInit(): void {

    const userId2 = localStorage.getItem("userId");
    if (userId2 == null) {
    // Redirect to login or show message
    alert("Please log in to add items to the cart.");
    // this.router.navigate(['/login']); // Optional: redirect
    return; // Exit function
    }
    this.userId = JSON.parse(userId2);
    console.log('this ', this.userId);
    
    this.cartService.getCart(this.userId).subscribe((res: any) => {
      console.log('res cart ', res);
      
      this.cart = res
      this.calculateTotal()

    })

  }

  calculateTotal(){

    this.total = 0

    if(this.cart?.items){

      this.cart.items.forEach((item:any)=>{

        const price = item.productPrice ? item.productPrice : 100

        this.total += price * item.quantity

      })

    }

  }

  placeOrder(){

    const userId = localStorage.getItem("userId")

    this.loading = true

    this.orderService.checkout(this.userId).subscribe((order:any)=>{

      localStorage.setItem("orderId", order.id)
      localStorage.setItem("orderAmount", this.total.toString());

      this.loading=false

      this.router.navigate(['/payment'])

    })

  }

}