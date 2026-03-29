import { Routes } from '@angular/router';
import {ProductListComponent} from './products/product-list/product-list.component';
import {ProductFormComponent} from './products/product-form/product-form.component';
import {ProductDetailsComponent} from './products/product-details/product-details.component';
import {OrderListComponent} from './orders/order-list/order-list.component';
import {OrderFormComponent} from './orders/order-form/order-form.component';
import {OrderDetailsComponent} from './orders/order-details/order-details.component';

export const routes: Routes = [
  { path: 'products', component: ProductListComponent },
  { path: 'products/new', component: ProductFormComponent },
  { path: 'products/:id', component: ProductDetailsComponent },
  { path: 'products/edit/:id', component: ProductFormComponent },

  { path: 'orders', component: OrderListComponent },
  { path: 'orders/new', component: OrderFormComponent },
  { path: 'orders/:id', component: OrderDetailsComponent },

  { path: '', redirectTo: '/products', pathMatch: 'full' }
];
