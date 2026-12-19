// Ponto de entrada do Angular: monta o componente principal na página.
// É o equivalente ao main.jsx do painel em React.
import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { AppComponent } from './app/app.component';

bootstrapApplication(AppComponent, appConfig).catch((erro) =>
  console.error(erro),
);
