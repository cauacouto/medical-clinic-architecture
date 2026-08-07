package com.vollmed.vollmed.infra.Endereco;

import jakarta.persistence.Embeddable;

@Embeddable
public class Endereco {

    private String cep;
    private int numero;
    private String complemento;
}
