package br.com.app.ohmyfood.entities;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Usuario {

    private Long id;

    private String nome;

    private String email;

    private String login;

    private String senha;

    private String nivelUsuario;

    private Date dataUltimaAlteracao;

    private Endereco endereco;
}
