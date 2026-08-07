package com.vollmed.vollmed.domin.consulta;

import java.time.LocalDateTime;
import java.util.UUID;

public record DadosAgendamentoConsulta(UUID medicoId, LocalDateTime datahora
                                       ) {
}
