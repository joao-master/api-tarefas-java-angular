import { ApplicationConfig } from '@angular/core';
import { provideHttpClient, withFetch } from '@angular/common/http';

// Configuração geral da aplicação.
// provideHttpClient libera o HttpClient, que o TarefaService usa
// para chamar a API. Sem esta linha, as chamadas HTTP não funcionam.
export const appConfig: ApplicationConfig = {
  providers: [provideHttpClient(withFetch())],
};
