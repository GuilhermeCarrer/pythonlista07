package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Filme {
    private UUID id;
    private String titulo;
    private String genero;
    private int capacidade;
    private int assentosOcupados;
    private List<Ingresso> ingressosVendidos;

    public Filme(String titulo, String genero, int capacidade) {
        this.id = UUID.randomUUID();
        this.titulo = titulo;
        this.genero = genero;
        this.capacidade = capacidade;
        this.assentosOcupados = 0;
        this.ingressosVendidos = new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public int getAssentosOcupados() {
        return assentosOcupados;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public void adicionarIngresso(Ingresso ingresso) {
        if (this.assentosOcupados < this.capacidade) {
            this.ingressosVendidos.add(ingresso);
            this.assentosOcupados++;
        }
    }

    public boolean removerIngresso(UUID ingressoId) {
        for (Ingresso ingresso : ingressosVendidos) {
            if (ingresso.getIngressoId().equals(ingressoId)) {
                ingressosVendidos.remove(ingresso);
                this.assentosOcupados--;
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", capacidade=" + capacidade +
                ", assentosOcupados=" + assentosOcupados +
                '}';
    }
}