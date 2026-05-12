package com.example;

import com.example.laudo.LaudoComercialBuilder;
import com.example.vistoriador.Vistoriador;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Comercial — Cenários adicionais de vistoria")
class ComputadorGamerBuilderTest {

    @Test @DisplayName("Imóvel comercial deve ter estrutura Ótimo")
    void comercialEstruturaOtimo() {
        LaudoComercialBuilder b = new LaudoComercialBuilder();
        b.novoLaudo(); b.avaliarEstrutura();
        assertEquals("Ótimo", b.getLaudo().getCondicaoEstrutura());
    }

    @Test @DisplayName("Imóvel comercial deve ter instalações Ótimo")
    void comercialInstalacoesOtimo() {
        LaudoComercialBuilder b = new LaudoComercialBuilder();
        b.novoLaudo(); b.avaliarInstalacoes();
        assertEquals("Ótimo", b.getLaudo().getCondicaoInstalacoes());
    }

    @Test @DisplayName("Parecer comercial deve ser Aprovado")
    void comercialAprovado() {
        LaudoComercialBuilder b = new LaudoComercialBuilder();
        b.novoLaudo(); b.emitirParecer();
        assertEquals("Aprovado", b.getLaudo().getParecer());
    }

    @Test @DisplayName("Galpão 500m² deve ter valor estimado correto")
    void galpaoValorCorreto() {
        LaudoComercialBuilder b = new LaudoComercialBuilder();
        b.novoLaudo(); b.preencherDadosGerais("Rod. X", "Eng", 500.0, 2019); b.estimarValor();
        assertEquals(6_000_000.0, b.getLaudo().getValorEstimadoReais(), 0.01);
    }

    @Test @DisplayName("Tipo deve ser Imóvel Comercial")
    void tipoComercial() {
        LaudoComercialBuilder b = new LaudoComercialBuilder();
        b.novoLaudo(); b.definirTipo();
        assertTrue(b.getLaudo().getTipoImovel().contains("Comercial"));
    }

    @Test @DisplayName("Laudo completo comercial deve ter vistoriador")
    void laudoCompletoTemVistoriador() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoComercialBuilder());
        var laudo = v.emitirLaudoCompleto("End C", "Arq. Lima", 800.0, 2021);
        assertEquals("Arq. Lima", laudo.getNomeVistoriador());
    }

    @Test @DisplayName("novoLaudo deve resetar tipo")
    void resetarTipo() {
        LaudoComercialBuilder b = new LaudoComercialBuilder();
        b.novoLaudo(); b.definirTipo();
        b.novoLaudo();
        assertNull(b.getLaudo().getTipoImovel());
    }
}
