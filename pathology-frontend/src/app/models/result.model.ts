export interface ResultRequest {
  resultValue: string;
  technicianNotes?: string;
}

export interface ResultResponse {
  id: number;
  orderId: number;
  orderNumber: string;
  patientName: string;
  testName: string;
  resultValue: string;
  technicianNotes?: string;
  completedAt: string;
}
