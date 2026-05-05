package br.com.app.ohmyfood.services;

import br.com.app.ohmyfood.dtos.AlterarSenhaDTO;
import br.com.app.ohmyfood.dtos.AtualizarUsuarioDTO;
import br.com.app.ohmyfood.dtos.CriarUsuarioDTO;
import br.com.app.ohmyfood.dtos.LoginDTO;
import br.com.app.ohmyfood.entities.Usuario;
import br.com.app.ohmyfood.repositories.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario criar(CriarUsuarioDTO dto) {
        if (usuarioRepository.existePorEmail(dto.email())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setLogin(dto.login());
        usuario.setSenha(passwordEncoder.encode(dto.senha()));
        usuario.setNivelUsuario(dto.nivelUsuario() != null ? dto.nivelUsuario() : "USER");
        usuario.setDataUltimaAlteracao(new Date());

        usuarioRepository.save(usuario);
        return usuario;
    }

    public Usuario atualizar(Long id, AtualizarUsuarioDTO dto) {
        Usuario usuario = usuarioRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        if (!usuario.getEmail().equals(dto.email()) && usuarioRepository.existePorEmail(dto.email())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setDataUltimaAlteracao(new Date());

        if (usuario.getEndereco() == null) {
            usuario.setEndereco(new br.com.app.ohmyfood.entities.Endereco());
        }

        usuario.getEndereco().setRua(dto.rua());
        usuario.getEndereco().setNumero(dto.numero());
        usuario.getEndereco().setCidade(dto.cidade());
        usuario.getEndereco().setCep(dto.cep());

        usuarioRepository.update(usuario, id);
        return usuario;
    }

    public void alterarSenha(Long id, AlterarSenhaDTO dto) {
        if (!dto.novaSenha().equals(dto.confirmacaoSenha())) {
            throw new IllegalArgumentException("Senhas não correspondem");
        }

        Usuario usuario = usuarioRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        if (!passwordEncoder.matches(dto.senhaAtual(), usuario.getSenha())) {
            throw new IllegalArgumentException("Senha atual inválida");
        }

        usuario.setSenha(passwordEncoder.encode(dto.novaSenha()));
        usuario.setDataUltimaAlteracao(new Date());

        usuarioRepository.update(usuario, id);
    }

    public Usuario autenticar(LoginDTO dto) {
        Usuario usuario = usuarioRepository.buscarPorLogin(dto.login())
                .orElseThrow(() -> new IllegalArgumentException("Login ou senha inválidos"));

        if (!passwordEncoder.matches(dto.senha(), usuario.getSenha())) {
            throw new IllegalArgumentException("Login ou senha inválidos");
        }

        return usuario;
    }

    public void deletar(Long id) {
        if (!usuarioRepository.buscarPorId(id).isPresent()) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }
        usuarioRepository.delete(id);
    }

    public List<Usuario> buscarPorNome(String nome) {
        return usuarioRepository.buscarPorNome(nome);
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    }
}

