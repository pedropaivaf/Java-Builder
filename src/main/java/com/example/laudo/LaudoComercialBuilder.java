package com.example.laudo;

/**
 * Builder concreto para vistoria de imóveis comerciais.
 */
public class LaudoComercialBuilder extends LaudoVistoriaBuilder {

    @Override
    public void definirTipo() {
        laudo.setTipoImovel("Imóvel Comercial");
    }

    @Override
    public void avaliarEstrutura() {
        laudo.setCondicaoEstrutura("Ótimo");
    }

    @Override
    public void avaliarInstalacoes() {
        laudo.setCondicaoInstalacoes("Ótimo");
        laudo.addRecomendacao("Adequar saídas de emergência conforme ABNT NBR 9077");
    }

    @Override
    public void estimarValor() {
        double valorPorM2 = 12000.0;
        laudo.setValorEstimadoReais(laudo.getAreaM2() * valorPorM2);
    }

    @Override
    public void emitirParecer() {
        laudo.setParecer("Aprovado");
    }
}
