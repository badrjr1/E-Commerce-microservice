import {Component, OnInit} from '@angular/core';
import {ActivatedRoute, RouterModule} from '@angular/router';
import {OrderService} from '../order.service';
import {Order} from '../../constant/order.model';
import {NgFor, NgIf} from '@angular/common';

@Component({
  selector: 'app-order-details',
  imports: [NgIf , NgFor , RouterModule],
  templateUrl: './order-details.component.html',
  styleUrl: './order-details.component.css'
})
export class OrderDetailsComponent implements OnInit{
  order?: Order;

  constructor(
    private route: ActivatedRoute,
    private orderService: OrderService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.orderService.getById(id).subscribe(data => this.order = data);
  }
}
