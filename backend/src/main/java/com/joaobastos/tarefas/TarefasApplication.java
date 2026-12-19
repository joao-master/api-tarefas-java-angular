package com.joaobastos.tarefas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação.
 *
 * A anotação @SpringBootApplication liga a configuração automática do
 * Spring Boot: ele procura as classes do projeto (controller, repository,
 * model) e monta tudo sozinho. É o equivalente ao Program.cs da API em C#.
 */
@SpringBootApplication
public class TarefasApplication {

    public static void main(String[] args) {
        SpringApplication.run(TarefasApplication.class, args);
    }
}
