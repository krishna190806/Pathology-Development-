import { Routes } from '@angular/router';
import { TestMasterComponent } from './components/test-master/test-master';
import { TestOrderComponent } from './components/test-order/test-order';
import { ResultEntryComponent } from './components/result-entry/result-entry';

export const routes: Routes = [
  { path: '', redirectTo: 'tests', pathMatch: 'full' },
  { path: 'tests', component: TestMasterComponent },
  { path: 'orders', component: TestOrderComponent },
  { path: 'results/:orderId', component: ResultEntryComponent },
  { path: '**', redirectTo: 'tests' }
];
