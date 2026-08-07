package com.vollmed.vollmed.domin.medico;

import com.vollmed.vollmed.domin.endereco.Endereco;

public class Medico {

    private String crm;
    private String nome;
    private Especialidade especialidade;
    private StatusMedico statusMedico;
    private Endereco endereco;



    public Medico(){}

    public Medico(String crm, String nome, Especialidade especialidade, StatusMedico statusMedico, Endereco endereco) {
        this.crm = crm;
        this.nome = nome;
        this.especialidade = especialidade;
        this.statusMedico = statusMedico;
        this.endereco = endereco;
    }


    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public StatusMedico getStatusMedico() {
        return statusMedico;
    }

    public void setStatusMedico(StatusMedico statusMedico) {
        this.statusMedico = statusMedico;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
