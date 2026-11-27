import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PathologyTest, TestRequest } from '../models/test.model';
import { OrderRequest, OrderResponse } from '../models/order.model';
import { ResultRequest, ResultResponse } from '../models/result.model';

@Injectable({
  providedIn: 'root'
})
export class PathologyApiService {
  private readonly baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getTests(name?: string): Observable<PathologyTest[]> {
    let params = new HttpParams();
    if (name && name.trim().length > 0) {
      params = params.set('name', name.trim());
    }
    return this.http.get<PathologyTest[]>(`${this.baseUrl}/tests`, { params });
  }

  addTest(test: TestRequest): Observable<PathologyTest> {
    return this.http.post<PathologyTest>(`${this.baseUrl}/tests`, test);
  }

  createOrder(order: OrderRequest): Observable<OrderResponse> {
    return this.http.post<OrderResponse>(`${this.baseUrl}/orders`, order);
  }

  getTodayOrders(): Observable<OrderResponse[]> {
    return this.http.get<OrderResponse[]>(`${this.baseUrl}/orders/today`);
  }

  saveResult(orderId: number, result: ResultRequest): Observable<ResultResponse> {
    return this.http.post<ResultResponse>(`${this.baseUrl}/orders/${orderId}/result`, result);
  }

  getResult(orderId: number): Observable<ResultResponse> {
    return this.http.get<ResultResponse>(`${this.baseUrl}/orders/${orderId}/result`);
  }
}
