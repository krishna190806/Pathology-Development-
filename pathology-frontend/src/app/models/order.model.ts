export type OrderStatus = 'PENDING' | 'COMPLETED';

export interface OrderRequest {
  patientName: string;
  phone: string;
  testId: number;
}

export interface OrderResponse {
  id: number;
  orderNumber: string;
  patientName: string;
  phone: string;
  testName: string;
  testCode: string;
  orderDate: string;
  status: OrderStatus;
}
