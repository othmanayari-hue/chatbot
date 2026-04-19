import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { BalanceAlert, BudgetComparison, RoundUpSummary } from './models';

@Injectable({
  providedIn: 'root'
})
export class ApiService {
  private readonly baseUrl = 'http://localhost:8080';

  constructor(private readonly http: HttpClient) {}

  getBudgetAnalysis(): Observable<BudgetComparison[]> {
    return this.http.get<BudgetComparison[]>(`${this.baseUrl}/api/budget-analysis`);
  }

  getBalanceAlert(): Observable<BalanceAlert> {
    return this.http.get<BalanceAlert>(`${this.baseUrl}/api/balance-alert`);
  }

  getRoundUp(): Observable<RoundUpSummary> {
    return this.http.get<RoundUpSummary>(`${this.baseUrl}/api/round-up`);
  }
}
