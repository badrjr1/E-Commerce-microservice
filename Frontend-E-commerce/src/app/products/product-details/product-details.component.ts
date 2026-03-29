import {Component, OnInit} from '@angular/core';
import {Product} from '../../constant/product.model';
import {ActivatedRoute, RouterModule} from '@angular/router';
import {ProductService} from '../product.service';
import {NgIf} from '@angular/common';

@Component({
  selector: 'app-product-details',
  imports: [NgIf , RouterModule],
  templateUrl: './product-details.component.html',
  styleUrl: './product-details.component.css'
})
export class ProductDetailsComponent implements OnInit {

  product?: Product;

  constructor(
    private route: ActivatedRoute,
    private service: ProductService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.service.getById(id).subscribe(p => this.product = p);
  }
}
