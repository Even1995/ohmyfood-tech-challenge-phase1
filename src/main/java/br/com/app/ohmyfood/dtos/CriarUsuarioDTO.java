package br.com.app.ohmyfood.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CriarUsuarioDTO(
    @NotBlank(message = "Nome é obrigatório")
    String nome,

    @Email(message = "Email deve ser válido")
    @NotBlank(message = "Email é obrigatório")
    String email,

    @NotBlank(message = "Login é obrigatório")
    String login,

    @NotBlank(message = "Senha é obrigatória")
    String senha,

    String nivelUsuario,
    String rua,
    String numero,
    String cidade,
    String cep
) {}

