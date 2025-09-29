import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { BehaviorSubject, Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Me, User, UserResponse } from '../models/user.model'; //../models/user.model

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = environment.apiUrl;
  private me!: Me;
  private userSubject = new BehaviorSubject<UserResponse | null>(null);
  public user$ = this.userSubject.asObservable();

  constructor(private http: HttpClient) {
    const storedUser = localStorage.getItem('auth_user');
    if (storedUser) {
      this.userSubject.next(JSON.parse(storedUser));
    }
  }

  setUser(user: UserResponse) {
    this.userSubject.next(user);
    localStorage.setItem('auth_user', JSON.stringify(user));
  }

  clearUser() {
    this.userSubject.next(null);
    localStorage.removeItem('auth_user');
  }

  // fetchUserMe(): void {
  //   const token = localStorage.getItem('auth-token');
  //   const headers = new HttpHeaders({
  //     'Content-Type': 'application/json',
  //     'Authorization': `Bearer ${token}`
  //   });
  //   this.http.get<Me>(`${this.apiUrl}/usuarios/me`, { headers })
  //     .subscribe({
  //       next: (user: Me) => {
  //         this.me = user;
  //         const mappedUser: UserResponse = {
  //           ...user,
  //           fullName: (user as any).fullName || '',
  //           document: (user as any).document || '',
  //           login: (user as any).login || '',
  //           dataCriacao: (user as any).datacriacao || '',
  //           saldo: (user as any).saldo || '',
  //           saldoDevedor: (user as any).saldodevedor || ''
  //         };
  //         this.setUser(mappedUser);
  //         localStorage.setItem('auth_user', JSON.stringify(mappedUser));
  //       },
  //       error: (err) => {
  //         console.error('Erro ao buscar usuário logado:', err);
  //       }
  //     })
  // }

  fetchUserMe(): void {
    const token = localStorage.getItem('auth-token');
    if (!token) return;

    const headers = new HttpHeaders({
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${token}`
    });

    this.http.get<UserResponse>(`${this.apiUrl}/usuarios/me`, { headers })
      .subscribe({
        next: (user) => {
          this.setUser(user);
        },
        error: (err) => {
          console.error('Erro ao buscar usuário logado:', err);
          this.clearUser();
        }
      });
  }

  login(username: string, password: string): Observable<any> {
    const body = new HttpParams()
      .set('username', username)
      .set('password', password)
      .set('grant_type', environment.grantType);

    const basicAuth = 'Basic ' + btoa(`${environment.clientId}:${environment.clientSecret}`);

    const headers = new HttpHeaders({
      'Content-Type': 'application/x-www-form-urlencoded',
      'Authorization': basicAuth
    });

    return this.http.post(`${this.apiUrl}/oauth2/token`, body.toString(), { headers });
  }

  deCodeToken = (token: string) => {
    try {
      const payload = JSON.parse(atob(token.split(".")[1]));
      return payload;
    } catch (error) {
      return null;
    }
  }

  saveToken(token: any): void {
    const expiresAt: number = Date.now();
    const decodedToken = this.deCodeToken(token.access_token);

    const authoInfo = {
      access_token: token.access_token,
      token_type: token.token_type,
      expires_in: token?.expires_in,
      expires_at: expiresAt,
      authorities: decodedToken?.authorities || [],
    }

    localStorage.setItem("auth-token", authoInfo.access_token);
    localStorage.setItem("token-type", authoInfo.token_type);
    localStorage.setItem("expires-in", authoInfo?.expires_in.toString());
    localStorage.setItem("token-expires-at", authoInfo.expires_at.toString());
    localStorage.setItem('token', JSON.stringify(token));
    this.fetchUserMe();
  }

  refreshUser(): void {
    this.fetchUserMe();
  }

  getToken(): string | null {
    return localStorage.getItem('auth-token');
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  logout(): void {
    localStorage.removeItem('auth-token');
    localStorage.removeItem('auth_user');
    localStorage.removeItem('expires-in');
    localStorage.removeItem('token');
    localStorage.removeItem('token-expires-at');
    localStorage.removeItem('token-type');
    this.clearUser();
  }

  isAuthenticated(): boolean {
    const token = localStorage.getItem('auth-token');
    return !!token;
  }

  create(user: User): Observable<any> {
    const body = new HttpParams()
      .set('fullname', user.fullname)
      .set('document', user.document)
      .set('login', user.login)
      .set('password', user.password);

    const headers = new HttpHeaders({
      'Content-Type': 'application/json'
    });
    const params = {
      'fullName': user.fullname,
      'document': user.document,
      'login': user.login,
      'password': user.password
    };
    return this.http.post(`${this.apiUrl}/usuarios`, params, { headers });
  }
}
