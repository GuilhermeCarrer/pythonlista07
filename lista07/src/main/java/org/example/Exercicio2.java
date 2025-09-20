package org.example;

import java.util.List;
import java.util.UUID;

public class Exercicio2 {
    public static void main(String[] args) {
        SistemaBiblioteca biblioteca = new SistemaBiblioteca();

        System.out.println("Livros disponíveis (GET /livros):");
        List<Livro> livros = biblioteca.getLivros();
        livros.forEach(System.out::println);


        UUID livroIdParaEmprestimo = livros.get(0).getId();
        Emprestimo novoEmprestimo = biblioteca.emprestarLivro(livroIdParaEmprestimo, "usuario123");

        if (novoEmprestimo != null) {
            System.out.println("\nEmpréstimo criado com sucesso: " + novoEmprestimo);
        } else {
            System.out.println("\nFalha ao emprestar o livro.");
        }

        System.out.println("\nEmpréstimos ativos (GET /emprestados):");
        biblioteca.getEmprestimos().forEach(System.out::println);

        System.out.println("\nLivros disponíveis após empréstimo:");
        biblioteca.getLivros().forEach(System.out::println);


        if (novoEmprestimo != null) {
            if (biblioteca.devolverLivro(novoEmprestimo.getEmprestimoId())) {
                System.out.println("\n--- Livro devolvido com sucesso! ---");
                System.out.println("Empréstimos ativos após devolução:");
                biblioteca.getEmprestimos().forEach(System.out::println);
                System.out.println("\nLivros disponíveis após devolução:");
                biblioteca.getLivros().forEach(System.out::println);
            } else {
                System.out.println("\nFalha ao devolver o livro.");
            }
        }
    }
}
