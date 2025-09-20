package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class RedeSocial {
    private Map<UUID, Usuario> usuarios;

    public RedeSocial() {
        this.usuarios = inicializarUsuarios();
    }

    private Map<UUID, Usuario> inicializarUsuarios() {
        Map<UUID, Usuario> usuariosMap = new HashMap<>();
        Usuario usuario1 = new Usuario("João", "joao@email.com");
        Usuario usuario2 = new Usuario("Maria", "maria@email.com");
        usuariosMap.put(usuario1.getId(), usuario1);
        usuariosMap.put(usuario2.getId(), usuario2);
        return usuariosMap;
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    public Usuario getUsuario(UUID id) {
        return usuarios.get(id);
    }

    public Tweet criarTweet(UUID usuarioId, String mensagem) {
        Usuario usuario = getUsuario(usuarioId);
        if (usuario != null) {
            Tweet novoTweet = new Tweet(mensagem);
            usuario.addTweet(novoTweet);
            return novoTweet;
        }
        return null;
    }

    public Tweet atualizarTweet(UUID usuarioId, UUID tweetId, String novaMensagem) {
        Usuario usuario = getUsuario(usuarioId);
        if (usuario != null) {
            for (Tweet tweet : usuario.getTweets()) {
                if (tweet.getTweetId().equals(tweetId)) {
                    tweet.setMensagem(novaMensagem);
                    return tweet;
                }
            }
        }
        return null;
    }

    public boolean deletarTweet(UUID usuarioId, UUID tweetId) {
        Usuario usuario = getUsuario(usuarioId);
        if (usuario != null) {
            return usuario.getTweets().removeIf(t -> t.getTweetId().equals(tweetId));
        }
        return false;
    }
}