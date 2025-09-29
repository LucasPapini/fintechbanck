# Frontend

This project was generated with [Angular CLI](https://github.com/angular/angular-cli) version 12.2.18.

## Development server

Run `ng serve` for a dev server. Navigate to `http://localhost:4200/`. The app will automatically reload if you change any of the source files.

# Dashboard Frontend

## Visão Geral

O frontend do dashboard permite ao usuário visualizar seu saldo, histórico de transações e realizar depósitos.
Implementado em **Angular**, utiliza **Reactive Forms**, **ngx-mask** para formatação de valores e **Bootstrap 5** para estilo.

O fluxo principal garante que os dados do usuário sejam carregados diretamente da API e não do `localStorage`, mantendo a consistência com o backend.

## Estrutura do projeto
```
src/
 └─ app/
     ├─ core/                  # Serviços singleton, guards, interceptors
     │   ├─ services/          # AuthService, ApiService, etc.
     │   ├─ guards/            # AuthGuard, LoginGuard, RootGuard
     │   └─ core.module.ts
     │
     ├─ layouts/               # Componentes de layout
     │   ├─ private-layout/    # Header + Sidebar + router-outlet
     │   └─ public-layout/     # Apenas router-outlet para login/cadastro
     │
     ├─ features/              # Páginas ou módulos com funcionalidade
     │   ├─ dashboard/         # DashboardComponent e módulo opcional
     │   ├─ login/             # LoginComponent e módulo opcional
     │   └─ usuario-cadastro/  # CadastroComponent
     │
     ├─ app-routing.module.ts  # Rotas principais
     ├─ app.component.ts
     ├─ app.component.html
     └─ app.module.ts
```
