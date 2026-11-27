export interface PathologyTest {
  id?: number;
  name: string;
  code: string;
  sampleType: string;
  normalRange: string;
  price: number;
}

export interface TestRequest {
  name: string;
  code: string;
  sampleType: string;
  normalRange: string;
  price: number;
}
