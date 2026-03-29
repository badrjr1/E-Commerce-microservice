import { Component } from '@angular/core';
import {RouterModule, RouterOutlet} from '@angular/router';
import {ProductListComponent} from './products/product-list/product-list.component';
import {NavbarComponent} from './shared/navbar/navbar.component';

@Component({
  selector: 'app-root',
  imports: [ NavbarComponent , RouterOutlet , RouterModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'Frontend-E-commerce';
}
