import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { BehaviorSubject, Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { DepositRequest, DepositResponse } from '../models/deposit.model';

@Injectable({
  providedIn: 'root'
})
export class DepositService {
  private apiUrl = environment.apiUrl;
  constructor(private http: HttpClient) { }

  createDeposit(request: DepositRequest): Observable<DepositResponse> {
    const token = localStorage.getItem('auth-token');
    const headers = new HttpHeaders({
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${token}`
    });

    return this.http.post<DepositResponse>(`${this.apiUrl}/transacao/deposito`, request, { headers });
  }
}
