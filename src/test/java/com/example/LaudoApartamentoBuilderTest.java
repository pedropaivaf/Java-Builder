package com.example;

import com.example.laudo.LaudoApartamentoBuilder;
import com.example.laudo.LaudoVistoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Laudo de Apartamento")
class LaudoApartamentoBuilderTest {

    private LaudoApartamentoBuilder builder;

    @BeforeEach
    void setUp() {
        builder = new LaudoApartamentoBuilder();
        builder.novoLaudo();
    }

    @Test @DisplayName("Tipo deve ser Apartamento Residencial")
    void tipoDeveSerApartamento() {
        builder.definirTipo();
        assertEquals("Apartamento Residencial", builder.getLaudo().getTipoImovel());
    }

    @Test @DisplayName("Estrutura deve ser avaliada como Bom")
    void estruturaDeveBom() {
        builder.avaliarEstrutura();
        assertEquals("Bom", builder.getLaudo().getCondicaoEstrutura());
    }

    @Test @DisplayName("Instalações devem ser avaliadas como Bom")
    void instalacoesDeveBom() {
        builder.avaliarInstalacoes();
        assertEquals("Bom", builder.getLaudo().getCondicaoInstalacoes());
    }

    @Test @DisplayName("Avaliar instalações deve gerar recomendações")
    void instalacoesDevemGerarRecomendacoes() {
        builder.avaliarInstalacoes();
        assertFalse(builder.getLaudo().getRecomendacoes().isEmpty());
    }

    @Test @DisplayName("Valor estimado deve ser baseado em 8500 por m²")
    void valorEstimadoDeveUsarM2() {
        builder.preencherDadosGerais("Rua X, 1", "Eng.", 100.0, 2010);
        builder.estimarValor();
        assertEquals(850000.0, builder.getLaudo().getValorEstimadoReais(), 0.01);
    }

    @Test @DisplayName("Parecer deve ser 'Aprovado com Ressalvas'")
    void parecerDeveSerAprovadoComRessalvas() {
        builder.emitirParecer();
        assertEquals("Aprovado com Ressalvas", builder.getLaudo().getParecer());
    }

    @Test @DisplayName("novoLaudo deve reiniciar o estado")
    void novoLaudoDeveResetar() {
        builder.definirTipo();
        builder.novoLaudo();
        assertNull(builder.getLaudo().getTipoImovel());
    }
}
