package com.game.sistema;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.game.sistema.model.Game;
import com.game.sistema.repository.GameRepository;

@SpringBootApplication
public class SistemaApplication implements CommandLineRunner {

    @Autowired
    private GameRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(SistemaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA LOJA DE GAMES ===");
        System.out.println("1 - Cadastrar jogo");
        System.out.println("2 - Listar jogos");
        System.out.print("Escolha: ");

        int opcao = sc.nextInt();
        sc.nextLine();

        if (opcao == 1) {

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();
            sc.nextLine();

            System.out.print("Categoria: ");
            String categoria = sc.nextLine();

            Game game = new Game(nome, preco, categoria);

            repository.save(game);

            System.out.println("Jogo salvo no MySQL com sucesso!");

        } else if (opcao == 2) {

            List<Game> lista = repository.findAll();

            for (Game g : lista) {
                System.out.println("----------------------");
                System.out.println("ID: " + g.getId());
                System.out.println("Nome: " + g.getNome());
                System.out.println("Preço: " + g.getPreco());
                System.out.println("Categoria: " + g.getCategoria());
            }
        }

        sc.close();
    }
}
