package org.example;

import java.util.UUID;

public class Ingresso {
    private UUID ingressoId;
    private UUID filmeId;
    private int assentoNumero;

    public Ingresso(UUID filmeId, int assentoNumero) {
        this.ingressoId = UUID.randomUUID();
        this.filmeId = filmeId;
        this.assentoNumero = assentoNumero;
    }

    public UUID getIngressoId() {
        return ingressoId;
    }

    public UUID getFilmeId() {
        return filmeId;
    }

    public int getAssentoNumero() {
        return assentoNumero;
    }

    @Override
    public String toString() {
        return "Ingresso{" +
                "ingressoId=" + ingressoId +
                ", filmeId=" + filmeId +
                ", assentoNumero=" + assentoNumero +
                '}';
    }
}