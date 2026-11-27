import { Component, OnInit, OnDestroy, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, ReactiveFormsModule, Validators } from '@angular/forms';
import { Subject, debounceTime, distinctUntilChanged, switchMap, takeUntil } from 'rxjs';
import { PathologyApiService } from '../../services/pathology-api.service';
import { PathologyTest, TestRequest } from '../../models/test.model';

@Component({
  selector: 'app-test-master',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './test-master.html',
  styleUrl: './test-master.css'
})
export class TestMasterComponent implements OnInit, OnDestroy {
  private fb = inject(FormBuilder);
  private api = inject(PathologyApiService);
  private destroy$ = new Subject<void>();

  tests = signal<PathologyTest[]>([]);
  errorMessage = signal<string>('');
  successMessage = signal<string>('');
  submitting = signal<boolean>(false);

  searchControl = new FormControl('');

  testForm = this.fb.nonNullable.group({
    name: ['', Validators.required],
    code: ['', Validators.required],
    sampleType: ['', Validators.required],
    normalRange: ['', Validators.required],
    price: [0, [Validators.required, Validators.min(0.01)]]
  });

  ngOnInit(): void {
    this.loadTests();

    this.searchControl.valueChanges
      .pipe(
        debounceTime(300),
        distinctUntilChanged(),
        switchMap((term) => this.api.getTests(term ?? '')),
        takeUntil(this.destroy$)
      )
      .subscribe({
        next: (data) => this.tests.set(data),
        error: (err) => this.errorMessage.set(err.error?.message || 'Failed to search tests')
      });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  loadTests(): void {
    const searchTerm = this.searchControl.value ?? '';
    this.api.getTests(searchTerm).subscribe({
      next: (data) => this.tests.set(data),
      error: (err) => this.errorMessage.set(err.error?.message || 'Failed to load tests')
    });
  }

  onSubmit(): void {
    this.errorMessage.set('');
    this.successMessage.set('');

    if (this.testForm.invalid) {
      this.testForm.markAllAsTouched();
      return;
    }

    this.submitting.set(true);
    const payload: TestRequest = this.testForm.getRawValue();

    this.api.addTest(payload).subscribe({
      next: (created) => {
        this.submitting.set(false);
        this.successMessage.set(`Test "${created.name}" (${created.code}) added successfully.`);
        this.testForm.reset({ name: '', code: '', sampleType: '', normalRange: '', price: 0 });
        this.loadTests();
      },
      error: (err) => {
        this.submitting.set(false);
        this.errorMessage.set(err.error?.message || 'Failed to add test. Please try again.');
      }
    });
  }
}
