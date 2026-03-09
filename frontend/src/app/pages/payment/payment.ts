import { Component, OnInit } from '@angular/core';
import { PaymentService } from '../../services/payment';
import { OrderService } from '../../services/order';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-payment',
  imports: [CommonModule, RouterLink, FormsModule],
  templateUrl: './payment.html',
  styleUrl: './payment.css',
})
export class PaymentComponent implements OnInit {

  orderId:any
  amount:number = 0
  method:string = "UPI"
  loading: boolean = false
  userId: any;

  constructor(
    private paymentService:PaymentService,
    private router:Router
  ){}

  ngOnInit(): void {

    this.orderId = localStorage.getItem("orderId");
    this.userId = localStorage.getItem("userId");

    // Example amount (should ideally come from order API)
    const storedAmount = localStorage.getItem("orderAmount")

    if(storedAmount){
      this.amount = Number(storedAmount)
    }

  }

  pay(){

    this.loading = true

    this.paymentService.pay(this.orderId, this.amount, this.method, this.userId)
    .subscribe((res:any)=>{

      this.loading=false

      this.router.navigate(['/order-success'])

    })

  }

}