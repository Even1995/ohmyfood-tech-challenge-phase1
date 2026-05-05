package br.com.app.ohmyfood.dtos;

import java.util.Date;

public record UsuarioDTO (

        Long id,

        String nome,

        String email,

        String login,

        String senha,

        String nivelUsuario,

        Date dataUltimaAlteracao,

        String rua,

        String numero,

        String cidade,

        String cep
){}