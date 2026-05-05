package br.com.app.ohmyfood.repositories;

import br.com.app.ohmyfood.entities.Usuario;

import java.util.List;
import java.util.Optional;


public interface UsuarioRepository {

    Integer save(Usuario usuario);

    Integer update(Usuario usuario, Long id);

    Integer delete(Long id);

    Optional<Usuario> buscarPorId(Long id);

    Optional<Usuario> buscarPorLogin(String login);

    List<Usuario> buscarPorNome(String nome);

    boolean existePorEmail(String email);
}
