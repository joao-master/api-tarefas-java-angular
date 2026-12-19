import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../environments/environment';
import { NovaTarefa, Tarefa } from './tarefa.model';

/**
 * Toda a conversa com a API fica neste arquivo (o "service").
 * O componente da tela não chama a API direto: ele pede para o service.
 * Assim, se a rota mudar, muda num lugar só.
 *
 * Cada método devolve um Observable. Pense nele como uma promessa:
 * a resposta ainda vai chegar. Quem chama usa .subscribe() para
 * receber o resultado quando ele vier (parecido com o .then() do fetch).
 */
@Injectable({ providedIn: 'root' })
export class TarefaService {
  private readonly url = `${environment.apiUrl}/tarefas`;

  // O Angular entrega o HttpClient pronto (injeção de dependência),
  // igual ao repository no controller Java.
  constructor(private http: HttpClient) {}

  // GET /tarefas
  listar(): Observable<Tarefa[]> {
    return this.http.get<Tarefa[]>(this.url);
  }

  // POST /tarefas
  criar(nova: NovaTarefa): Observable<Tarefa> {
    return this.http.post<Tarefa>(this.url, nova);
  }

  // PUT /tarefas/{id} — usado para concluir e reabrir a tarefa.
  atualizar(tarefa: Tarefa): Observable<Tarefa> {
    return this.http.put<Tarefa>(`${this.url}/${tarefa.id}`, tarefa);
  }

  // DELETE /tarefas/{id}
  apagar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
