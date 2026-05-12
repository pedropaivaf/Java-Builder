package com.example.vistoriador;

import com.example.laudo.LaudoVistoria;
import com.example.laudo.LaudoVistoriaBuilder;

/**
 * Diretor — orquestra a emissão do laudo de acordo com o tipo de imóvel.
 */
public class Vistoriador {

    private LaudoVistoriaBuilder builder;

    public void setBuilder(LaudoVistoriaBuilder builder) {
        this.builder = builder;
    }

    public LaudoVistoria emitirLaudoCompleto(String endereco, String nomeVistoriador,
                                              double areaM2, int anoConstrucao) {
        builder.novoLaudo();
        builder.preencherDadosGerais(endereco, nomeVistoriador, areaM2, anoConstrucao);
        builder.definirTipo();
        builder.avaliarEstrutura();
        builder.avaliarInstalacoes();
        builder.estimarValor();
        builder.emitirParecer();
        return builder.getLaudo();
    }

    public LaudoVistoria emitirLaudoPreliminar(String endereco, String nomeVistoriador,
                                                double areaM2, int anoConstrucao) {
        builder.novoLaudo();
        builder.preencherDadosGerais(endereco, nomeVistoriador, areaM2, anoConstrucao);
        builder.definirTipo();
        builder.avaliarEstrutura();
        // sem instalações, valor ou parecer — laudo preliminar
        return builder.getLaudo();
    }
}
