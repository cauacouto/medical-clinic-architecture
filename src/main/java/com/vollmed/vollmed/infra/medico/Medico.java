package com.vollmed.vollmed.infra.medico;

import com.vollmed.vollmed.domin.medico.Especialidade;
import com.vollmed.vollmed.domin.medico.StatusMedico;
import com.vollmed.vollmed.infra.Endereco.Endereco;
import com.vollmed.vollmed.infra.consulta.Consulta;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "MEDICO_DB")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private UUID uuid;
    @NotBlank
    private String crm;
    private String nome;
    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;
    @Enumerated(EnumType.STRING)
    private StatusMedico statusMedico;
    @OneToMany(mappedBy = "medico")
    private List<Consulta> consultas = new ArrayList<>();
    private Endereco endereco;
}
