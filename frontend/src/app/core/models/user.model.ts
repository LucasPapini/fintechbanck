export interface User {
  fullname: string;
  document: string;
  login: string;
  password: string;
  datacriacao?: string;
  saldo?: number;
  saldodevedor?: number;
}

export interface UserResponse {
  id: number;
  fullName: string;
  document: string;
  login: string;
  saldo: number;
  saldoDevedor: number;
  dataCriacao: string;
}

export interface Me {
  document: string;
  fullName: string;
  id: number;
  login: string;
}
