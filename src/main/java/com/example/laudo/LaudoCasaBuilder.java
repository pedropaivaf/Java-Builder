package com.example.laudo;

/**
 * Builder concreto para vistoria de casas.
 */
public class LaudoCasaBuilder extends LaudoVistoriaBuilder {

    @Override
    public void definirTipo() {
        laudo.setTipoImovel("Casa Residencial");
    }

    @Override
    public void avaliarEstrutura() {
        laudo.setCondicaoEstrutura("Regular");
        laudo.addRecomendacao("Impermeabilizar telhado");
        laudo.addRecomendacao("Reparar trincas na fachada");
    }

    @Override
    public void avaliarInstalacoes() {
        laudo.setCondicaoInstalacoes("Regular");
        laudo.addRecomendacao("Substituir fiação elétrica do quarteirão");
    }

    @Override
    public void estimarValor() {
        double valorPorM2 = 5800.0;
        laudo.setValorEstimadoReais(laudo.getAreaM2() * valorPorM2);
    }

    @Override
    public void emitirParecer() {
        laudo.setParecer("Aprovado com Ressalvas");
    }
}
