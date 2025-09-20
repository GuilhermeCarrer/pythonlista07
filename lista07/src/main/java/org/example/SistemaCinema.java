package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class SistemaCinema {
    private Map<UUID, Filme> filmes;

    public SistemaCinema() {
        this.filmes = new HashMap<>();
    }

    // CRUD de Filmes
    public List<Filme> getFilmes() {
        return new ArrayList<>(filmes.values());
    }

    public Filme getFilme(UUID id) {
        return filmes.get(id);
    }

    public Filme criarFilme(String titulo, String genero, int capacidade) {
        Filme novoFilme = new Filme(titulo, genero, capacidade);
        filmes.put(novoFilme.getId(), novoFilme);
        return novoFilme;
    }

    public Filme atualizarFilme(UUID id, String novoTitulo, String novoGenero) {
        Filme filme = getFilme(id);
        if (filme != null) {
            filme.setTitulo(novoTitulo);
            filme.setGenero(novoGenero);
            return filme;
        }
        return null;
    }

    public boolean deletarFilme(UUID id) {
        return filmes.remove(id) != null;
    }

    // Ingressos
    public Ingresso comprarIngresso(UUID filmeId) {
        Filme filme = getFilme(filmeId);
        if (filme != null) {
            if (filme.getAssentosOcupados() < filme.getCapacidade()) {
                Ingresso novoIngresso = new Ingresso(filmeId, filme.getAssentosOcupados() + 1);
                filme.adicionarIngresso(novoIngresso);
                return novoIngresso;
            }
        }
        return null;
    }

    public boolean devolverIngresso(UUID filmeId, UUID ingressoId) {
        Filme filme = getFilme(filmeId);
        if (filme != null) {
            return filme.removerIngresso(ingressoId);
        }
        return false;
    }
}