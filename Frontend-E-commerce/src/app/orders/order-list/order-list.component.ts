import { Component } from '@angular/core';
import {NgFor} from '@angular/common';
import {Order} from '../../constant/order.model';
import {OrderService} from '../order.service';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-order-list',
  imports: [NgFor , RouterLink],
  templateUrl: './order-list.component.html',
  styleUrl: './order-list.component.css'
})
export class OrderListComponent {
  constructor(private service: OrderService) { }
  orders : Order[]=[];

  ngOnInit(): void {
    this.loadOrders();
  }

  loadOrders() {
    this.service.getAll().subscribe(data => this.orders = data);
  }

  delete(id: number) {
    this.service.delete(id).subscribe(() => this.loadOrders());
  }
}
