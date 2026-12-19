// O formato de uma tarefa, igual ao JSON que a API Java devolve.
// O TypeScript usa isso para avisar se eu escrever um campo errado.
export interface Tarefa {
  id: number;
  titulo: string;
  descricao: string | null;
  concluida: boolean;
  criadaEm: string;
}

// Para criar uma tarefa nova, só título e descrição são enviados.
// Quem gera id, concluida e criadaEm é o backend.
export interface NovaTarefa {
  titulo: string;
  descricao: string;
}
