import {Component, OnInit} from '@angular/core';
import {FormArray, FormBuilder, FormGroup, ReactiveFormsModule} from '@angular/forms';
import {ProductService} from '../../products/product.service';
import {OrderService} from '../order.service';
import {Order} from '../../constant/order.model';
import {NgFor} from '@angular/common';
import {Product} from '../../constant/product.model';
import {Router, RouterModule} from '@angular/router';

@Component({
  selector: 'app-order-form',
  imports: [ReactiveFormsModule, NgFor , RouterModule ],
  templateUrl: './order-form.component.html',
  styleUrl: './order-form.component.css'
})
export class OrderFormComponent implements OnInit {

  form!: FormGroup;
  products: Product[] = [];

  constructor(
    private fb: FormBuilder,
    private productService: ProductService,
    private orderService: OrderService,
    private router: Router
  ) {}

  ngOnInit() {
    this.form = this.fb.group({
      client: this.fb.group({
        nom: [''],
        prenom: [''],
        email: ['']
      }),
      items: this.fb.array([])
    });

    this.productService.getAll().subscribe(p => this.products = p);
  }

  get items(): FormArray {
    return this.form.get('items') as FormArray;
  }

  addItem() {
    this.items.push(
      this.fb.group({
        productId: [],
        quantity: [1]
      })
    );
  }

  removeItem(i: number) {
    this.items.removeAt(i);
  }

  submit() {
    const order : Order = {
      client: this.form.value.client,
      items: this.form.value.items
    };

    console.log(order);
    this.orderService.create(order).subscribe(() => {
      alert("Commande créée !");
      this.router.navigate(['/orders']).then(r => {});
    });
  }
}
