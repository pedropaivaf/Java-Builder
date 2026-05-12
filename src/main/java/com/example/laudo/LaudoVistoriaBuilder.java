package com.example.laudo;

import java.time.LocalDate;

/**
 * Builder abstrato — define os passos de elaboração de um laudo de vistoria.
 */
public abstract class LaudoVistoriaBuilder {

    protected LaudoVistoria laudo;

    public void novoLaudo() {
        this.laudo = new LaudoVistoria();
    }

    public LaudoVistoria getLaudo() { return laudo; }

    public abstract void definirTipo();
    public abstract void avaliarEstrutura();
    public abstract void avaliarInstalacoes();
    public abstract void estimarValor();
    public abstract void emitirParecer();

    public void preencherDadosGerais(String endereco, String vistoriador, double areaM2, int anoConstrucao) {
        laudo.setEnderecoCompleto(endereco);
        laudo.setNomeVistoriador(vistoriador);
        laudo.setDataVistoria(LocalDate.now());
        laudo.setAreaM2(areaM2);
        laudo.setAnoConstucao(anoConstrucao);
    }
}
