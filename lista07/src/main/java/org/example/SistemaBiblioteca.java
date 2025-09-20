package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class SistemaBiblioteca {
    private Map<UUID, Livro> livrosDisponiveis;
    private Map<UUID, Emprestimo> emprestimosAtivos;

    public SistemaBiblioteca() {
        this.livrosDisponiveis = inicializarLivros();
        this.emprestimosAtivos = new HashMap<>();
    }

    private Map<UUID, Livro> inicializarLivros() {
        Map<UUID, Livro> livros = new HashMap<>();
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien");
        Livro livro2 = new Livro("Duna", "Frank Herbert");
        Livro livro3 = new Livro("A Revolução dos Bichos", "George Orwell");
        livros.put(livro1.getId(), livro1);
        livros.put(livro2.getId(), livro2);
        livros.put(livro3.getId(), livro3);
        return livros;
    }

    public List<Livro> getLivros() {
        return new ArrayList<>(livrosDisponiveis.values());
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<>(emprestimosAtivos.values());
    }

    public Emprestimo emprestarLivro(UUID livroId, String usuarioId) {
        if (livrosDisponiveis.containsKey(livroId)) {
            Livro livro = livrosDisponiveis.remove(livroId);
            Emprestimo novoEmprestimo = new Emprestimo(livroId, usuarioId);
            emprestimosAtivos.put(novoEmprestimo.getEmprestimoId(), novoEmprestimo);
            return novoEmprestimo;
        }
        return null;
    }

    public boolean devolverLivro(UUID emprestimoId) {
        if (emprestimosAtivos.containsKey(emprestimoId)) {
            Emprestimo emprestimo = emprestimosAtivos.remove(emprestimoId);
            UUID livroId = emprestimo.getLivroId();
            Livro livroDevolvido = new Livro("Livro Devolvido", "Autor Desconhecido");
            livrosDisponiveis.put(livroId, livroDevolvido);
            return true;
        }
        return false;
    }
}
