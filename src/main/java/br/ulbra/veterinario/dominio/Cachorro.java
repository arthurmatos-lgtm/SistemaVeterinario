package br.ulbra.veterinario.dominio;

import br.ulbra.veterinario.cobranca.CobrancaCachorro;
import br.ulbra.veterinario.cobranca.PoliticaDeCobranca;

public class Cachorro extends Animal {
    public Cachorro(String nome) {
        super(nome);
    }

    @Override
    public String getTipo() {
        return "CACHORRO";
    }

    @Override
    public PoliticaDeCobranca criarPoliticaDeCobranca() {
        return new CobrancaCachorro();
    }
}
