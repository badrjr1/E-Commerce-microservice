import {Component, OnInit} from '@angular/core';
import {ProductService} from '../product.service';
import {Product} from '../../constant/product.model';
import {NgFor} from '@angular/common';
import {RouterLink, RouterModule} from '@angular/router';

@Component({
  selector: 'app-product-list',
  imports: [NgFor , RouterLink , RouterModule],
  templateUrl: './product-list.component.html',
  styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit {
  constructor(private service: ProductService) { }

  products: Product[] = [];

  ngOnInit(): void {
    this.load();
  }

  load() {
    this.service.getAll().subscribe(res => this.products = res);
  }

  delete(id: number) {
    this.service.delete(id).subscribe(() => this.load());
  }

}
