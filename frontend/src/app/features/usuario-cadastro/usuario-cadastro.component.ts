import { Component, OnInit } from '@angular/core';
import { AbstractControl, FormBuilder, FormGroup, ValidationErrors, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { User } from '../../core/models/user.model';

@Component({
  selector: 'app-usuario-cadastro',
  templateUrl: './usuario-cadastro.component.html',
  styleUrls: ['./usuario-cadastro.component.scss']
})
export class UsuarioCadastroComponent implements OnInit {
  cadastroForm: FormGroup;
  loading = false;
  errorMessage = '';

  constructor(
    private formBuilder: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.cadastroForm = this.formBuilder.group({
      fullname: ['', [Validators.required, Validators.minLength(3)]],
      document: ['', [Validators.required, this.cpfValidator]],
      login: ['', [Validators.required, Validators.minLength(3)]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    })
  }

  cpfValidator(e: AbstractControl): ValidationErrors | null {
    const document = e.value;
    if (!document) return null;

    let Soma = 0;
    let Resto;

    if (document == "00000000000") return { cpfInvalido: true };

    for (let i = 1; i <= 9; i++) {
      Soma += parseInt(document.substring(i - 1, i)) * (11 - i);
    }
    Resto = (Soma * 10) % 11;

    if (Resto === 10 || Resto === 11) Resto = 0;
    if (Resto !== parseInt(document.substring(9, 10))) return { cpfInvalido: true };

    Soma = 0;
    for (let i = 1; i <= 10; i++) {
      Soma += parseInt(document.substring(i - 1, i)) * (12 - i);
    }
    Resto = (Soma * 10) % 11;

    if (Resto === 10 || Resto === 11) Resto = 0;
    if (Resto !== parseInt(document.substring(10, 11))) return { cpfInvalido: true };

    return null;
  }

  ngOnInit(): void {
  }

  onSubmit(): void {
    if (this.cadastroForm.invalid) {
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    const newUser: User = this.cadastroForm.value;

    this.authService.create(newUser).subscribe(
      (response) => {
        console.log('response: ', response)
        setTimeout(() => {
          this.loading = false;
          this.router.navigate(['/login'])
        }, 1500)
      },
      (error) => {
        this.errorMessage = error.error.error;
        this.loading = false;
      }
    )
  }

  get fullname() { return this.cadastroForm.get('fullname') }
  get document() { return this.cadastroForm.get('document') }
  get login() { return this.cadastroForm.get('login') }
  get password() { return this.cadastroForm.get('password') }
}
