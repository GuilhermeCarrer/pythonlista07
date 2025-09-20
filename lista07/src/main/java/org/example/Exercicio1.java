package org.example;

import java.util.List;

public class Exercicio1 {
    public static void main(String[] args) {
        TimeDeFutebol time = new TimeDeFutebol();

        System.out.println("Time Titular (GET /principal):");
        List<Jogador> titulares = time.getTitulares();
        for (int i = 0; i < titulares.size(); i++) {
            System.out.println("Posição " + i + ": " + titulares.get(i));
        }

        System.out.println("\nJogadores Reservas (GET /reservas):");
        time.getReservas().forEach(System.out::println);

        if (time.substituirJogador(8, 3)) {
            System.out.println("\n--- Substituição realizada com sucesso! ---");
            System.out.println("Novo Time Titular:");
            List<Jogador> novosTitulares = time.getTitulares();
            for (int i = 0; i < novosTitulares.size(); i++) {
                System.out.println("Posição " + i + ": " + novosTitulares.get(i));
            }
            System.out.println("\nNovos Reservas:");
            time.getReservas().forEach(System.out::println);
        } else {
            System.out.println("\nFalha na substituição.");
        }
    }
}