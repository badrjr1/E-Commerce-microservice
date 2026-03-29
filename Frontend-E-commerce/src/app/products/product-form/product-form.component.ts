import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule} from '@angular/forms';
import {ActivatedRoute, Router, RouterLink, RouterModule} from '@angular/router';
import {ProductService} from '../product.service';
import {Product} from '../../constant/product.model';

@Component({
  selector: 'app-product-form',
  imports: [ReactiveFormsModule , RouterModule , RouterLink ],
  templateUrl: './product-form.component.html',
  styleUrl: './product-form.component.css'
})
export class ProductFormComponent implements OnInit {

  form!: FormGroup;
  productId?: number;

  constructor(
    private fb: FormBuilder,
    private route: ActivatedRoute,
    private service: ProductService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.productId = Number(this.route.snapshot.paramMap.get('id'));

    this.form = this.fb.group({
      name: [''],
      price: [0],
      stock: [0]
    });

    if (this.productId) {
      this.service.getById(this.productId).subscribe(p => this.form.patchValue(p));
    }
  }

  submit() {
    const product: Product = this.form.value;

    if (this.productId) {
      this.service.update(this.productId, product).subscribe(() => {
        alert('Produit modifié');
        this.router.navigate(['/products']).then(r => {});
      });
    } else {
      this.service.create(product).subscribe(() => {
        alert('Produit créé');
        this.router.navigate(['/products']).then(r => {});
      });
    }
  }
}
