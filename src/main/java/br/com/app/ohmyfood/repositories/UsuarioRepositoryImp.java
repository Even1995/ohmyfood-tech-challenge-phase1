package br.com.app.ohmyfood.repositories;

import br.com.app.ohmyfood.entities.Usuario;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepositoryImp implements UsuarioRepository {

    private final JdbcClient jdbcClient;

    public UsuarioRepositoryImp(JdbcClient jdbcClient){
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Integer save(Usuario usuario) {
        return this.jdbcClient
                .sql("INSERT INTO usuarios(nome, email, login, senha, nivel_usuario, data_ultima_alteracao, rua, numero, cidade, cep) VALUES (:nome, :email, :login, :senha, :nivel_usuario, :data_ultima_alteracao, :rua, :numero, :cidade, :cep)")
                .param("nome", usuario.getNome())
                .param("email", usuario.getEmail())
                .param("login", usuario.getLogin())
                .param("senha", usuario.getSenha())
                .param("nivel_usuario", usuario.getNivelUsuario())
                .param("data_ultima_alteracao", usuario.getDataUltimaAlteracao())
                .param("rua", usuario.getEndereco() != null ? usuario.getEndereco().getRua() : null)
                .param("numero", usuario.getEndereco() != null ? usuario.getEndereco().getNumero() : null)
                .param("cidade", usuario.getEndereco() != null ? usuario.getEndereco().getCidade() : null)
                .param("cep", usuario.getEndereco() != null ? usuario.getEndereco().getCep() : null)
                .update();
    }

    @Override
    public Integer update(Usuario usuario, Long id) {
        return this.jdbcClient
                .sql("UPDATE usuarios SET nome = :nome, email = :email, login = :login, senha = :senha, nivel_usuario = :nivel_usuario, data_ultima_alteracao = :data_ultima_alteracao, rua = :rua, numero = :numero, cidade = :cidade, cep = :cep WHERE id = :id")
                .param("id", id)
                .param("nome", usuario.getNome())
                .param("email", usuario.getEmail())
                .param("login", usuario.getLogin())
                .param("senha", usuario.getSenha())
                .param("nivel_usuario", usuario.getNivelUsuario())
                .param("data_ultima_alteracao", usuario.getDataUltimaAlteracao())
                .param("rua", usuario.getEndereco() != null ? usuario.getEndereco().getRua() : null)
                .param("numero", usuario.getEndereco() != null ? usuario.getEndereco().getNumero() : null)
                .param("cidade", usuario.getEndereco() != null ? usuario.getEndereco().getCidade() : null)
                .param("cep", usuario.getEndereco() != null ? usuario.getEndereco().getCep() : null)
                .update();
    }

    @Override
    public Integer delete(Long id) {
        return this.jdbcClient
                .sql("DELETE FROM usuarios WHERE id = :id")
                .param("id", id)
                .update();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return this.jdbcClient
                .sql("SELECT id, nome, email, login, senha, nivel_usuario, data_ultima_alteracao, rua, numero, cidade, cep FROM usuarios WHERE id = :id")
                .param("id", id)
                .query((rs, rowNum) -> mapResultSetToUsuario(rs))
                .optional();
    }

    @Override
    public Optional<Usuario> buscarPorLogin(String login) {
        return this.jdbcClient
                .sql("SELECT id, nome, email, login, senha, nivel_usuario, data_ultima_alteracao, rua, numero, cidade, cep FROM usuarios WHERE login = :login")
                .param("login", login)
                .query((rs, rowNum) -> mapResultSetToUsuario(rs))
                .optional();
    }

    @Override
    public List<Usuario> buscarPorNome(String nome) {
        return this.jdbcClient
                .sql("SELECT id, nome, email, login, senha, nivel_usuario, data_ultima_alteracao, rua, numero, cidade, cep FROM usuarios WHERE nome LIKE :nome")
                .param("nome", "%" + nome + "%")
                .query((rs, rowNum) -> mapResultSetToUsuario(rs))
                .list();
    }

    @Override
    public boolean existePorEmail(String email) {
        Integer count = this.jdbcClient
                .sql("SELECT COUNT(*) FROM usuarios WHERE email = :email")
                .param("email", email)
                .query(Integer.class)
                .single();
        return count > 0;
    }

    private Usuario mapResultSetToUsuario(java.sql.ResultSet rs) throws java.sql.SQLException {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getLong("id"));
        usuario.setNome(rs.getString("nome"));
        usuario.setEmail(rs.getString("email"));
        usuario.setLogin(rs.getString("login"));
        usuario.setSenha(rs.getString("senha"));
        usuario.setNivelUsuario(rs.getString("nivel_usuario"));
        usuario.setDataUltimaAlteracao(rs.getTimestamp("data_ultima_alteracao") != null ? new java.util.Date(rs.getTimestamp("data_ultima_alteracao").getTime()) : null);

        br.com.app.ohmyfood.entities.Endereco endereco = new br.com.app.ohmyfood.entities.Endereco();
        endereco.setRua(rs.getString("rua"));
        endereco.setNumero(rs.getString("numero"));
        endereco.setCidade(rs.getString("cidade"));
        endereco.setCep(rs.getString("cep"));
        usuario.setEndereco(endereco);

        return usuario;
    }
}
