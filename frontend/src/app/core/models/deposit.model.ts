export interface DepositResponse {
  id: number;
  userId: number;
  value: number;
  dataCriacao: string;
}
export interface DepositRequest {
  idUsuario: number;
  valorDeposito: number;
}
