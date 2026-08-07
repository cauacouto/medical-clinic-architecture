package com.vollmed.vollmed.infra.paciente;

import com.vollmed.vollmed.infra.Endereco.Endereco;
import com.vollmed.vollmed.infra.consulta.Consulta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "PACIENTE_DB")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private UUID uuid;
    @Column(unique = true,nullable = false)
    private String cpf;
    private String nome;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private Endereco endereco;
    @OneToMany(mappedBy = "paciente")
    private List<Consulta> consultaList = new ArrayList<>();
}
