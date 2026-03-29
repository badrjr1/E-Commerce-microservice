import {Injectable} from '@angular/core';
import {API_URL} from '../constant/api.url';
import {HttpClient} from '@angular/common/http';
import {Order} from '../constant/order.model';

@Injectable({
  providedIn: 'root'
})
export class OrderService {
  private baseUrl = API_URL + 'orders';

  constructor(private http: HttpClient) {
  }

  getAll() {
    return this.http.get<Order[]>(this.baseUrl);
  }

  getById(id: number) {
    return this.http.get<Order>(`${this.baseUrl}/${id}`);
  }

  create(order: Order) {
    return this.http.post(this.baseUrl, order,
      {responseType: 'text'});
  }

  updateStatus(id: number, status: string) {
    return this.http.put<Order>(`${this.baseUrl}/upstatus/${id}`, status);
  }

  delete(id: number) {
    return this.http.delete(`${this.baseUrl}/${id}`,
      {responseType: 'text'});
  }
}
