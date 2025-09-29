import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { UserResponse } from 'src/app/core/models/user.model';
import { AuthService } from 'src/app/core/services/auth.service';
import { DepositService } from 'src/app/core/services/deposit.service';
import { TransactionsService } from 'src/app/core/services/transactions.service';
declare var bootstrap: any;
@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {
  depositoForm: FormGroup;
  user: UserResponse = {
    id: 0,
    fullName: '',
    document: '',
    login: '',
    saldo: 0,
    saldoDevedor: 0,
    dataCriacao: ''
  };
  depositAmount: number = 0;
  loading = false;
  errorMessage = '';
  loadingTransactions = false;
  transactions: any[] = [];
  errorTransactions = '';
  constructor(private authService: AuthService, private formBuilder: FormBuilder, private depositService: DepositService, private transactionsService: TransactionsService) {
    this.depositoForm = this.formBuilder.group({
      deposit: [
        '',
        [
          Validators.required,
          Validators.min(0.01) // valor mínimo permitido
        ]
      ]
    });
  }

  ngOnInit(): void {
    this.loadTransactions();
    this.authService.fetchUserMe();
    this.authService.user$.subscribe(u => {
      if (u !== null) this.user = u;
    });
  }

  formatCurrency(value: number | undefined): string {
    const amount = value ?? 0;
    return amount.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
  }

  formatValue(value: number | undefined): string {
    if (value === null || value === undefined) return '';

    return new Intl.NumberFormat('pt-BR', {
      style: 'currency',
      currency: 'BRL',
    }).format(value);
  }

  getCurrentDateTime(): string {
    const date = new Date();

    const day = String(date.getDate()).padStart(2, '0');
    const month = String(date.getMonth() + 1).padStart(2, '0'); // meses começam do 0
    const year = date.getFullYear();

    const hours = String(date.getHours()).padStart(2, '0');
    const minutes = String(date.getMinutes()).padStart(2, '0');

    return `${day}/${month}/${year} ${hours}:${minutes}`;
  }

  onSubmit(): void {
    if (this.depositoForm.invalid) {
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    const newDeposit = {
      idUsuario: this.user.id,
      valorDeposito: Number(this.depositoForm.value.deposit.toString().replace('.', '').replace(',', '.'))
    };

    console.log("newDeposit:: ", newDeposit)

    this.depositService.createDeposit(newDeposit).subscribe(
      (response) => {
        console.log('response: ', response)
        setTimeout(() => {
          this.authService.refreshUser();
          this.loading = false;
          this.depositoForm.reset();
          const modalEl = document.getElementById('depositar');
          if (modalEl) {
            const modal = bootstrap.Modal.getInstance(modalEl) || new bootstrap.Modal(modalEl);
            modal.hide();
          }
          this.loadTransactions();
        }, 1500)
      },
      (error) => {
        this.errorMessage = error.error.error;
        this.loading = false;
      }
    )
  }

  loadTransactions(): void {
    // console.log("Entrou aqui:: ")
    // const userLocal = JSON.parse(localStorage.getItem('auth_user'))
    // if (!this.user?.id) {
    //   console.log("Caiu no if !this.user?.id");
    //   console.log("User:: ", this.user)
    //   console.log("User Local:: ", localStorage.getItem('auth_user'))
    //   console.log("userLocal:: ", userLocal);

    //   return;
    // }

    const userLocal = localStorage.getItem('auth_user');

    if (!userLocal) {
      console.log("Nenhum usuário encontrado no localStorage");
      return;
    }
    const userObj: UserResponse = JSON.parse(userLocal);
    console.log("userLocal:: ", userObj)
    this.loadingTransactions = true;
    this.transactionsService.getAllTransactionUserLogged(userObj.id).subscribe({
      next: (res: any) => {
        this.transactions = res.content;
        this.loadingTransactions = false;
      },
      error: (err) => {
        this.errorTransactions = 'Erro ao carregar transações';
        console.error(err);
        this.loadingTransactions = false;
      }
    });
  }

  get deposit() {
    return this.depositoForm.get('deposit');
  }
  get futureBalance(): number {
    return (this.user?.saldo ?? 0) + this.depositAmount;
  }
}
