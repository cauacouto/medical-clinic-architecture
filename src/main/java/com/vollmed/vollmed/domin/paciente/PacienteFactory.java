package com.vollmed.vollmed.domin.paciente;

import com.vollmed.vollmed.domin.endereco.Endereco;

public class PacienteFactory {

    private Paciente paciente;


public Paciente cadastrarComNomeCpf(String nome,String cpf){
    this.paciente = new Paciente(cpf,nome,"");
    return this.paciente;
}


    private Endereco endereco;

    public Paciente CadastrarPacienteComEndereco(String cep,Integer numero,String complemento){

        this.paciente.setEndereco(new Endereco(cep,numero,complemento));
        return this.paciente;
    }

}