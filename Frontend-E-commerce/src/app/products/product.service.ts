import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Product} from '../constant/product.model';
import {API_URL} from '../constant/api.url';

@Injectable({
  providedIn: 'root'
})
@Injectable({providedIn: 'root'})
export class ProductService {
  private baseUrl = API_URL + 'products';

  constructor(private http: HttpClient) {
  }

  getAll() {
    return this.http.get<Product[]>(this.baseUrl);
  }

  getById(id: number) {
    return this.http.get<Product>(`${this.baseUrl}/${id}`);
  }

  create(product: Product) {
    return this.http.post(this.baseUrl, product ,
      {responseType: 'text'});
  }

  update(id: number, product: Product) {
    return this.http.put(`${this.baseUrl}/${id}`, product,
      {responseType: 'text'});
  }

  delete(id: number) {
    return this.http.delete(`${this.baseUrl}/${id}`,
      {responseType: 'text'});
  }
}

