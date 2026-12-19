package com.joaobastos.tarefas.repository;

import com.joaobastos.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acesso ao banco de dados.
 *
 * Só de estender JpaRepository, o Spring já entrega os métodos prontos:
 * findAll() (listar), findById(id) (buscar uma), save(tarefa) (salvar)
 * e deleteById(id) (apagar). Não precisa escrever SQL para o básico.
 *
 * Os dois tipos entre < > são: a entidade (Tarefa) e o tipo do id (Long).
 */
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
