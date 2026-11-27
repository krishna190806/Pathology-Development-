import { Component, OnInit, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { PathologyApiService } from '../../services/pathology-api.service';
import { OrderResponse } from '../../models/order.model';
import { ResultRequest, ResultResponse } from '../../models/result.model';

@Component({
  selector: 'app-result-entry',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './result-entry.html',
  styleUrl: './result-entry.css'
})
export class ResultEntryComponent implements OnInit {
  private fb = inject(FormBuilder);
  private route = inject(ActivatedRoute);
  private api = inject(PathologyApiService);

  orderId = signal<number>(0);
  order = signal<OrderResponse | null>(null);
  result = signal<ResultResponse | null>(null);
  loading = signal<boolean>(true);
  submitting = signal<boolean>(false);
  errorMessage = signal<string>('');

  resultForm = this.fb.nonNullable.group({
    resultValue: ['', Validators.required],
    technicianNotes: ['']
  });

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('orderId');
    const id = Number(idParam);
    this.orderId.set(id);

    if (!id || Number.isNaN(id)) {
      this.errorMessage.set('Invalid order ID.');
      this.loading.set(false);
      return;
    }

    this.loadOrderAndResult(id);
  }

  private loadOrderAndResult(id: number): void {
    this.loading.set(true);

    // Load order info from today's orders list
    this.api.getTodayOrders().subscribe({
      next: (orders) => {
        const matched = orders.find((o) => o.id === id) ?? null;
        this.order.set(matched);
      },
      error: () => {
        // Non-fatal if today's orders fails; result response also carries order details
      }
    });

    // Check if result already exists
    this.api.getResult(id).subscribe({
      next: (existingResult) => {
        this.result.set(existingResult);
        this.loading.set(false);
      },
      error: (err) => {
        if (err.status === 404) {
          // No result yet — show entry form
          this.result.set(null);
        } else {
          this.errorMessage.set(err.error?.message || 'Failed to load result details.');
        }
        this.loading.set(false);
      }
    });
  }

  onSubmit(): void {
    this.errorMessage.set('');

    if (this.resultForm.invalid) {
      this.resultForm.markAllAsTouched();
      return;
    }

    this.submitting.set(true);
    const raw = this.resultForm.getRawValue();
    const payload: ResultRequest = {
      resultValue: raw.resultValue,
      technicianNotes: raw.technicianNotes || undefined
    };

    this.api.saveResult(this.orderId(), payload).subscribe({
      next: (saved) => {
        this.submitting.set(false);
        this.result.set(saved);
      },
      error: (err) => {
        this.submitting.set(false);
        this.errorMessage.set(err.error?.message || 'Failed to save result.');
      }
    });
  }
}
