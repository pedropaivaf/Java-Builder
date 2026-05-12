package com.example.laudo;

/**
 * Builder concreto para vistoria de apartamentos residenciais.
 */
public class LaudoApartamentoBuilder extends LaudoVistoriaBuilder {

    @Override
    public void definirTipo() {
        laudo.setTipoImovel("Apartamento Residencial");
    }

    @Override
    public void avaliarEstrutura() {
        // Apartamentos em condomínio geralmente têm estrutura compartilhada bem mantida
        laudo.setCondicaoEstrutura("Bom");
    }

    @Override
    public void avaliarInstalacoes() {
        laudo.setCondicaoInstalacoes("Bom");
        laudo.addRecomendacao("Verificar vedação de janelas");
        laudo.addRecomendacao("Inspecionar encanamento da cozinha");
    }

    @Override
    public void estimarValor() {
        double valorPorM2 = 8500.0;
        laudo.setValorEstimadoReais(laudo.getAreaM2() * valorPorM2);
    }

    @Override
    public void emitirParecer() {
        laudo.setParecer("Aprovado com Ressalvas");
    }
}
