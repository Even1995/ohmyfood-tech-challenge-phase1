package br.com.app.ohmyfood.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AtualizarUsuarioDTO(
    @NotBlank(message = "Nome é obrigatório")
    String nome,
    
    @Email(message = "Email deve ser válido")
    @NotBlank(message = "Email é obrigatório")
    String email,
    
    String rua,
    String numero,
    String cidade,
    String cep
) {}

