import { Component, OnInit, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { PathologyApiService } from '../../services/pathology-api.service';
import { PathologyTest } from '../../models/test.model';
import { OrderRequest, OrderResponse } from '../../models/order.model';

@Component({
  selector: 'app-test-order',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './test-order.html',
  styleUrl: './test-order.css'
})
export class TestOrderComponent implements OnInit {
  private fb = inject(FormBuilder);
  private api = inject(PathologyApiService);

  tests = signal<PathologyTest[]>([]);
  orders = signal<OrderResponse[]>([]);
  errorMessage = signal<string>('');
  successMessage = signal<string>('');
  submitting = signal<boolean>(false);

  readonly todayDate = new Date().toISOString().split('T')[0];

  orderForm = this.fb.nonNullable.group({
    patientName: ['', Validators.required],
    phone: ['', [Validators.required, Validators.pattern(/^\d{10}$/)]],
    testId: [0, [Validators.required, Validators.min(1)]]
  });

  ngOnInit(): void {
    this.loadTests();
    this.loadTodayOrders();
  }

  loadTests(): void {
    this.api.getTests().subscribe({
      next: (data) => this.tests.set(data),
      error: (err) => this.errorMessage.set(err.error?.message || 'Failed to load tests')
    });
  }

  loadTodayOrders(): void {
    this.api.getTodayOrders().subscribe({
      next: (data) => this.orders.set(data),
      error: (err) => this.errorMessage.set(err.error?.message || 'Failed to load today orders')
    });
  }

  onSubmit(): void {
    this.errorMessage.set('');
    this.successMessage.set('');

    if (this.orderForm.invalid) {
      this.orderForm.markAllAsTouched();
      return;
    }

    this.submitting.set(true);
    const raw = this.orderForm.getRawValue();
    const payload: OrderRequest = {
      patientName: raw.patientName,
      phone: raw.phone,
      testId: Number(raw.testId)
    };

    this.api.createOrder(payload).subscribe({
      next: (created) => {
        this.submitting.set(false);
        this.successMessage.set(`Order ${created.orderNumber} created for ${created.patientName}.`);
        this.orderForm.reset({ patientName: '', phone: '', testId: 0 });
        this.loadTodayOrders();
      },
      error: (err) => {
        this.submitting.set(false);
        this.errorMessage.set(err.error?.message || 'Failed to create order.');
      }
    });
  }
}
