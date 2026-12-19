import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Tarefa } from './tarefa.model';
import { TarefaService } from './tarefa.service';

/**
 * A tela principal.
 *
 * Um componente no Angular junta três arquivos:
 * - este .ts   -> a lógica e os dados
 * - o .html    -> o que aparece na tela
 * - o .css     -> o visual
 *
 * "standalone: true" é o jeito atual do Angular: o componente declara
 * o que ele usa (imports) sem precisar de um módulo separado.
 * FormsModule libera o [(ngModel)], que liga o campo do formulário
 * à variável. CommonModule libera o *ngFor e o *ngIf no HTML.
 */
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent implements OnInit {
  tarefas: Tarefa[] = [];
  novoTitulo = '';
  novaDescricao = '';
  carregando = false;
  erro = '';

  constructor(private tarefaService: TarefaService) {}

  // ngOnInit roda uma vez quando a tela abre.
  // É o lugar de buscar a lista inicial (parecido com o useEffect do React).
  ngOnInit(): void {
    this.carregar();
  }

  carregar(): void {
    this.carregando = true;
    this.erro = '';
    this.tarefaService.listar().subscribe({
      next: (tarefas) => {
        this.tarefas = tarefas;
        this.carregando = false;
      },
      error: () => {
        this.erro =
          'Não consegui falar com a API. Confira se o backend Java está rodando na porta 8080.';
        this.carregando = false;
      },
    });
  }

  adicionar(): void {
    const titulo = this.novoTitulo.trim();
    if (!titulo) {
      return;
    }
    this.tarefaService
      .criar({ titulo, descricao: this.novaDescricao.trim() })
      .subscribe({
        next: (criada) => {
          this.tarefas = [...this.tarefas, criada];
          this.novoTitulo = '';
          this.novaDescricao = '';
        },
        error: () => {
          this.erro = 'Não consegui criar a tarefa. Tente de novo.';
        },
      });
  }

  // Marca como concluída (ou reabre). Manda a tarefa inteira com o
  // campo concluida invertido, usando o PUT da API.
  alternarConcluida(tarefa: Tarefa): void {
    const atualizada = { ...tarefa, concluida: !tarefa.concluida };
    this.tarefaService.atualizar(atualizada).subscribe({
      next: (salva) => {
        this.tarefas = this.tarefas.map((t) => (t.id === salva.id ? salva : t));
      },
      error: () => {
        this.erro = 'Não consegui atualizar a tarefa. Tente de novo.';
      },
    });
  }

  apagar(tarefa: Tarefa): void {
    this.tarefaService.apagar(tarefa.id).subscribe({
      next: () => {
        this.tarefas = this.tarefas.filter((t) => t.id !== tarefa.id);
      },
      error: () => {
        this.erro = 'Não consegui apagar a tarefa. Tente de novo.';
      },
    });
  }

  // Quantas tarefas ainda estão em aberto (mostra no topo da lista).
  get emAberto(): number {
    return this.tarefas.filter((t) => !t.concluida).length;
  }
}
