import { Component, OnInit } from '@angular/core';
import { OrderService } from '../../services/order';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-order',
  imports: [CommonModule, RouterLink],
  templateUrl: './order.html',
  styleUrl: './order.css',
})
export class OrderComponent implements OnInit {

  order:any
  loading:boolean = true

  constructor(
    private orderService:OrderService,
    private router:Router
  ){}

  ngOnInit(): void {

    const orderId = localStorage.getItem("orderId")

    if(orderId){

      this.orderService.getOrder(JSON.parse(orderId))
        .subscribe((res: any) => {
        console.log('getorder res' , res);
        
          this.order = res
          if (this.order.status === 'SUCCESS') localStorage.setItem("orderAmount", "0");
          else localStorage.setItem("orderAmount", res.totalAmount);
        this.loading = false

      })

    }

  }

  payNow(){

    this.router.navigate(['/payment'])

  }

}