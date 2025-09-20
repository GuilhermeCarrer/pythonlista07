package org.example;

import java.util.ArrayList;
import java.util.List;

public class TimeDeFutebol {
    private List<Jogador> elenco;

    public TimeDeFutebol() {
        this.elenco = inicializarTime();
    }

    private List<Jogador> inicializarTime() {
        List<Jogador> time = new ArrayList<>();
        // Titulares (0-10)
        time.add(new Jogador("Alisson", "Goleiro", 33));
        time.add(new Jogador("Marquinhos", "Zagueiro", 31));
        time.add(new Jogador("Thiago Silva", "Zagueiro", 40));
        time.add(new Jogador("Danilo", "Lateral Direito", 33));
        time.add(new Jogador("Alex Sandro", "Lateral Esquerdo", 33));
        time.add(new Jogador("Casemiro", "Volante", 33));
        time.add(new Jogador("Bruno Guimarães", "Meia", 28));
        time.add(new Jogador("Lucas Paquetá", "Meia", 28));
        time.add(new Jogador("Neymar", "Atacante", 33));
        time.add(new Jogador("Vinícius Júnior", "Atacante", 25));
        time.add(new Jogador("Rodrygo", "Atacante", 24));
        // Reservas (11-20)
        time.add(new Jogador("Ederson", "Goleiro", 32));
        time.add(new Jogador("Eder Militão", "Zagueiro", 27));
        time.add(new Jogador("Antony", "Atacante", 25));
        time.add(new Jogador("Richarlison", "Atacante", 28));
        time.add(new Jogador("Gabriel Jesus", "Atacante", 28));
        return time;
    }

    public List<Jogador> getTitulares() {
        return elenco.subList(0, 11);
    }

    public List<Jogador> getReservas() {
        return elenco.subList(11, elenco.size());
    }

    public boolean substituirJogador(int posicaoTitular, int posicaoReserva) {
        if (posicaoTitular >= 0 && posicaoTitular < 11 &&
                posicaoReserva >= 0 && posicaoReserva < getReservas().size()) {

            Jogador titular = elenco.get(posicaoTitular);
            Jogador reserva = getReservas().get(posicaoReserva);

            elenco.set(posicaoTitular, reserva);
            elenco.set(11 + posicaoReserva, titular); // Devolve o titular para a posição de reserva

            return true;
        }
        return false;
    }
}