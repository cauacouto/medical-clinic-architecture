package com.vollmed.vollmed.domin.consulta;

import com.vollmed.vollmed.domin.medico.Medico;
import com.vollmed.vollmed.domin.medico.StatusMedico;
import com.vollmed.vollmed.domin.paciente.Paciente;

import java.time.LocalDateTime;

public class Consulta {

    private String cpfPaciente;
    private String crmMedico;
    private LocalDateTime dataHora;
    private StatusConsulta statusConsulta;


    public String getCpfPaciente() {
        return cpfPaciente;
    }

    public void setCpfPaciente(String cpfPaciente) {
        this.cpfPaciente = cpfPaciente;
    }

    public String getCrmMedico() {
        return crmMedico;
    }

    public void setCrmMedico(String crmMedico) {
        this.crmMedico = crmMedico;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusConsulta getStatusConsulta() {
        return statusConsulta;
    }

    public void setStatusConsulta(StatusConsulta statusConsulta) {
        this.statusConsulta = statusConsulta;
    }
}
