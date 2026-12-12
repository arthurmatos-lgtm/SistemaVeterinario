package br.ulbra.veterinario.dominio;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ClinicaVeterinariaTest {

    private static final LocalDateTime ENTRADA = LocalDateTime.of(2026, 10, 19, 19, 0);

    private ClinicaVeterinaria clinica;


    @Test
    public void saidaDeveLiberarConsultorioECobrarPeloTipoDoAnimal() {
        FichaAtendimento ficha = clinica.iniciarAtendimento(new Gato("Mingau"), ENTRADA);

        RegistroAtendimento registro = clinica.finalizarAtendimento(ficha, ENTRADA.plusMinutes(20));

        assertEquals(80.00, registro.valorCobrado(), 0.001);
        assertEquals(2, clinica.consultoriosLivres());
    }

    @Test
    public void saidaDeveGerarRegistroComDadosDoAtendimento() {
        FichaAtendimento ficha = clinica.iniciarAtendimento(new Cachorro("Rex"), ENTRADA);

        RegistroAtendimento registro = clinica.finalizarAtendimento(ficha, ENTRADA.plusMinutes(30));

        assertEquals("Rex", registro.nomeAnimal());
        assertEquals("CACHORRO", registro.tipoAnimal());
        assertEquals(100.0, registro.valorCobrado(), 0.001);
    }

    @Test
    public void naoDevePermitirSaidaAnteriorAEntrada() {
        FichaAtendimento ficha = clinica.iniciarAtendimento(new Cachorro("Thor"), ENTRADA);

        HorarioAtendimentoInvalidoException excecao = assertThrows(HorarioAtendimentoInvalidoException.class,
                () -> clinica.finalizarAtendimento(ficha, ENTRADA.minusMinutes(5)));

        assertEquals(HorarioAtendimentoInvalidoException.class, excecao.getClass());
    }

    @Test
    public void listaDeConsultoriosNaoPodeSerAlteradaDeFora() {
        UnsupportedOperationException excecao = assertThrows(UnsupportedOperationException.class,
                () -> clinica.getConsultorios().clear());

        assertEquals(UnsupportedOperationException.class, excecao.getClass());
        assertTrue(!clinica.getConsultorios().isEmpty());
    }
}
