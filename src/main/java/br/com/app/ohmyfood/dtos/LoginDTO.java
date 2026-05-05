package br.com.app.ohmyfood.dtos;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(
    @NotBlank(message = "Login é obrigatório")
    String login,
    
    @NotBlank(message = "Senha é obrigatória")
    String senha
) {}

