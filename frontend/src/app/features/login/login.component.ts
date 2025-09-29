import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AuthService } from '../../core/services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit {
  loginForm: FormGroup;
  loading = false;
  errorMessage = '';

  constructor(
    private formBuilder: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.loginForm = this.formBuilder.group({
      username: ['', [Validators.required, Validators.minLength(3)]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  ngOnInit(): void {
  }

  onSubmit(): void {
    if (this.loginForm.invalid) {
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    const { username, password } = this.loginForm.value;

    this.authService.login(username, password).subscribe(
      (response) => {
        console.log('Login bem-sucedido!', response);
        // Salvar o token
        if (response.access_token) {
          this.authService.saveToken(response);
        }

        setTimeout(() => {
          this.loading = false;
          this.router.navigate(['/dashboard']);
        }, 1500);

      },
      (error) => {
        console.error('Erro no login:', error);
        this.errorMessage = 'Email ou senha inválidos';
        this.loading = false;
      }
    );
  }

  // Getters para facilitar o acesso no template
  get username() { return this.loginForm.get('username'); }
  get password() { return this.loginForm.get('password'); }
}
