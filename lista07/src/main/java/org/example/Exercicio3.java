package org.example;

import java.util.UUID;

public class Exercicio3 {
    public static void main(String[] args) {
        RedeSocial redeSocial = new RedeSocial();
        UUID joaoId = redeSocial.getUsuarios().get(0).getId();

        System.out.println("Usuários (GET /usuarios):");
        redeSocial.getUsuarios().forEach(System.out::println);


        Tweet tweetJoao = redeSocial.criarTweet(joaoId, "Olá mundo, este é meu primeiro tweet!");
        if (tweetJoao != null) {
            System.out.println("\nTweet criado: " + tweetJoao);
        }

        System.out.println("\nTweets do João (GET /usuarios/{id}/tweets):");
        redeSocial.getUsuario(joaoId).getTweets().forEach(System.out::println);


        Tweet tweetAtualizado = redeSocial.atualizarTweet(joaoId, tweetJoao.getTweetId(), "Olá mundo, tweet editado!");
        if (tweetAtualizado != null) {
            System.out.println("\nTweet atualizado: " + tweetAtualizado);
        }


        if (redeSocial.deletarTweet(joaoId, tweetJoao.getTweetId())) {
            System.out.println("\n--- Tweet deletado com sucesso! ---");
        } else {
            System.out.println("\nFalha ao deletar o tweet.");
        }

        System.out.println("\nTweets do João após a deleção:");
        redeSocial.getUsuario(joaoId).getTweets().forEach(System.out::println);
    }
}