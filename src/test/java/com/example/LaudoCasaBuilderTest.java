package com.example;

import com.example.laudo.LaudoCasaBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Laudo de Casa Residencial")
class LaudoCasaBuilderTest {

    private LaudoCasaBuilder builder;

    @BeforeEach
    void setUp() {
        builder = new LaudoCasaBuilder();
        builder.novoLaudo();
    }

    @Test @DisplayName("Tipo deve ser Casa Residencial")
    void tipoDeveSerCasa() {
        builder.definirTipo();
        assertEquals("Casa Residencial", builder.getLaudo().getTipoImovel());
    }

    @Test @DisplayName("Estrutura deve ser avaliada como Regular")
    void estruturaDeveSerRegular() {
        builder.avaliarEstrutura();
        assertEquals("Regular", builder.getLaudo().getCondicaoEstrutura());
    }

    @Test @DisplayName("Avaliar estrutura deve gerar recomendações de reparo")
    void estruturaDeveGerarRecomendacoes() {
        builder.avaliarEstrutura();
        assertTrue(builder.getLaudo().getRecomendacoes().stream()
            .anyMatch(r -> r.contains("telhado") || r.contains("fachada")));
    }

    @Test @DisplayName("Valor estimado deve ser baseado em 5800 por m²")
    void valorEstimadoDeveUsarM2() {
        builder.preencherDadosGerais("Rua Y, 2", "Eng.", 200.0, 1990);
        builder.estimarValor();
        assertEquals(1160000.0, builder.getLaudo().getValorEstimadoReais(), 0.01);
    }

    @Test @DisplayName("Casa deve ter valor menor por m² que apartamento")
    void casaDeveVailerMenosQueApartamento() {
        builder.preencherDadosGerais("Rua Y, 2", "Eng.", 100.0, 2000);
        builder.estimarValor();
        assertTrue(builder.getLaudo().getValorEstimadoReais() < 850000.0);
    }
}
