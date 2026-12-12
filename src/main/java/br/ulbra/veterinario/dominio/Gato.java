package br.ulbra.veterinario.dominio;

import br.ulbra.veterinario.cobranca.CobrancaGato;
import br.ulbra.veterinario.cobranca.PoliticaDeCobranca;

public class Gato extends Animal {
    public Gato(String nome) {
        super(nome);
    }

    @Override
    public String getTipo() {
        return "GATO";
    }

    @Override
    public PoliticaDeCobranca criarPoliticaDeCobranca() {
        return new CobrancaGato();
    }
}
