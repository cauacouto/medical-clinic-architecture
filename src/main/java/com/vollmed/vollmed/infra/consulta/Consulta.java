package com.vollmed.vollmed.infra.consulta;

import com.vollmed.vollmed.domin.consulta.StatusConsulta;
import com.vollmed.vollmed.infra.medico.Medico;
import com.vollmed.vollmed.infra.paciente.Paciente;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "CONSULTA_DB")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id",nullable = false)
    private Medico medico;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id",nullable = false)
    private Paciente paciente;
    @NotNull
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    private StatusConsulta statusConsulta = StatusConsulta.AGENDADA;

}
