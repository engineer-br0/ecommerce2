import { Routes } from '@angular/router';
import { LoginComponent } from './pages/login/login';
import { ProductListComponent } from './pages/products/products';
import { CartComponent } from './pages/cart/cart';
import { CheckoutComponent } from './pages/checkout/checkout';
import { PaymentComponent } from './pages/payment/payment';
import { OrderComponent } from './pages/order/order';
import { OrderSuccess } from './pages/order-success/order-success';
import { RegisterComponent } from './pages/register/register';

export const routes: Routes = [

{ path: "", component: ProductListComponent },
    
{ path: 'login', component: LoginComponent },

{path: 'register', component: RegisterComponent},

{path:'products',component:ProductListComponent},

{path:'cart',component:CartComponent},

{ path: 'checkout', component: CheckoutComponent },

{path: 'order', component: OrderComponent},

{ path: 'payment', component: PaymentComponent },

{path: 'order-success', component:OrderSuccess}

]