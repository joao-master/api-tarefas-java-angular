package com.joaobastos.tarefas.controller;

import com.joaobastos.tarefas.model.Tarefa;
import com.joaobastos.tarefas.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * As rotas da API. Todas começam com /tarefas.
 *
 * @RestController: os métodos devolvem JSON direto (não uma página).
 * @CrossOrigin: libera o front Angular (http://localhost:4200) a chamar
 * esta API (http://localhost:8080). Sem isso o navegador bloqueia a
 * chamada por serem portas diferentes. Isso se chama CORS.
 */
@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "http://localhost:4200")
public class TarefaController {

    private final TarefaRepository repository;

    // O Spring entrega o repository pronto aqui (injeção de dependência).
    // Não precisamos dar "new" em nada.
    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // GET /tarefas -> lista todas as tarefas
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // GET /tarefas/1 -> uma tarefa pelo id. Se não existir, responde 404.
    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tarefa não encontrada"));
    }

    // POST /tarefas -> cria uma tarefa nova. Responde 201 (criado).
    // @RequestBody: pega o JSON do corpo da requisição e monta o objeto.
    // @Valid: confere as regras da classe Tarefa (ex.: título obrigatório).
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa) {
        // Ignora qualquer id que venha no JSON: quem gera o id é o banco.
        tarefa.setId(null);
        Tarefa salva = repository.save(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    // PUT /tarefas/1 -> atualiza título, descrição e concluida.
    // O front usa esta rota também para marcar como concluída:
    // ele manda a tarefa inteira com concluida = true (ou false).
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @Valid @RequestBody Tarefa dados) {
        Tarefa tarefa = buscar(id);
        tarefa.setTitulo(dados.getTitulo());
        tarefa.setDescricao(dados.getDescricao());
        tarefa.setConcluida(dados.isConcluida());
        return repository.save(tarefa);
    }

    // DELETE /tarefas/1 -> apaga. Responde 204 (deu certo, sem conteúdo).
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Tarefa não encontrada");
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
