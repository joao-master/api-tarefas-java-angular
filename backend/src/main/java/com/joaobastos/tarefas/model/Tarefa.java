package com.joaobastos.tarefas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

/**
 * Uma tarefa.
 *
 * @Entity diz ao JPA que esta classe vira uma tabela no banco.
 * Cada atributo vira uma coluna. O JSON que a API recebe e devolve
 * tem os mesmos nomes dos atributos: id, titulo, descricao, concluida, criadaEm.
 */
@Entity
@Table(name = "tarefas")
public class Tarefa {

    // Chave primária. O banco gera o número sozinho (1, 2, 3...).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @NotBlank: não aceita título vazio nem só com espaços.
    // Se vier vazio, a API responde 400 (erro de validação).
    @NotBlank(message = "O título é obrigatório")
    @Size(max = 120, message = "O título pode ter no máximo 120 caracteres")
    @Column(nullable = false, length = 120)
    private String titulo;

    @Size(max = 500, message = "A descrição pode ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;

    @Column(nullable = false)
    private boolean concluida = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime criadaEm;

    // Roda automaticamente antes de salvar uma tarefa nova no banco.
    // Assim quem cria a tarefa não precisa mandar a data.
    @PrePersist
    public void antesDeSalvar() {
        if (criadaEm == null) {
            criadaEm = LocalDateTime.now();
        }
    }

    // Getters e setters: o Spring e o JPA usam esses métodos para
    // ler e preencher os atributos (que são privados).
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }

    public void setCriadaEm(LocalDateTime criadaEm) {
        this.criadaEm = criadaEm;
    }
}
