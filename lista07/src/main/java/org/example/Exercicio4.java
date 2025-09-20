package org.example;

import java.util.List;
import java.util.UUID;

public class Exercicio4 {
    public static void main(String[] args) {
        SistemaCinema cinema = new SistemaCinema();


        Filme filme1 = cinema.criarFilme("Interestelar", "Ficção Científica", 100);
        Filme filme2 = cinema.criarFilme("A Chegada", "Ficção Científica", 80);
        System.out.println("Filmes criados:");
        cinema.getFilmes().forEach(System.out::println);


        Ingresso ingresso1 = cinema.comprarIngresso(filme1.getId());
        if (ingresso1 != null) {
            System.out.println("\nIngresso comprado para " + filme1.getTitulo() + ": " + ingresso1);
            System.out.println("Assentos ocupados agora: " + filme1.getAssentosOcupados());
        }


        Filme filmeAtualizado = cinema.atualizarFilme(filme1.getId(), "Interestelar - Edição Especial", "Ficção Científica/Drama");
        System.out.println("\nFilme atualizado: " + filmeAtualizado);


        if (cinema.deletarFilme(filme2.getId())) {
            System.out.println("\nFilme '" + filme2.getTitulo() + "' deletado com sucesso.");
        }
        System.out.println("Filmes restantes:");
        cinema.getFilmes().forEach(System.out::println);


        if (ingresso1 != null && cinema.devolverIngresso(filme1.getId(), ingresso1.getIngressoId())) {
            System.out.println("\n--- Ingresso devolvido com sucesso! ---");
            System.out.println("Assentos ocupados agora: " + filme1.getAssentosOcupados());
        } else {
            System.out.println("\nFalha ao devolver o ingresso.");
        }
    }
}
