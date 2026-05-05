package br.com.app.ohmyfood.entities;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Endereco {

    private String rua;

    private String numero;

    private String cidade;

    private String cep;
}
