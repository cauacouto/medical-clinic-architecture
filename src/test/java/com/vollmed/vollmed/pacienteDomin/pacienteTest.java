package com.vollmed.vollmed.pacienteDomin;

import com.vollmed.vollmed.domin.endereco.Endereco;
import com.vollmed.vollmed.domin.paciente.Paciente;
import com.vollmed.vollmed.domin.paciente.PacienteFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class pacienteTest {




    @Test
    void deveCadastrarPaciente(){
        Paciente paciente = new Paciente(
                "123.456.789-10","couto","caca@exemplo.com"
        );
        Assertions.assertEquals("123.456.789-10",paciente.getCpf());
    }


    @Test
    void deveNãoPermitirCadastarPacienteComCpfFormatoInvalido(){

        String cpf = "123-456-789-10";

        IllegalArgumentException exeception = Assertions.assertThrows(IllegalArgumentException.class, () ->
                 new Paciente(
                cpf,"couto","caua@exemplo.com"
        ));
        Assertions.assertEquals("cpf fora do padrão",exeception.getMessage());
    }




    @Test
    void deveCadastrarPacienteComEndereco(){
        PacienteFactory factory = new PacienteFactory();

        Paciente paciente = factory.cadastrarComNomeCpf("couto","123.456.789-10");
        Assertions.assertEquals("couto",paciente.getNome());

        paciente = factory.CadastrarPacienteComEndereco("25946250",80,"apt20");

        Assertions.assertEquals("apt20",paciente.getEndereco().getComplemento());
    }
}
