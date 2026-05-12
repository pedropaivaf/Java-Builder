package com.example;

import com.example.laudo.LaudoComercialBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Laudo de Imóvel Comercial")
class LaudoComercialBuilderTest {

    private LaudoComercialBuilder builder;

    @BeforeEach
    void setUp() {
        builder = new LaudoComercialBuilder();
        builder.novoLaudo();
    }

    @Test @DisplayName("Tipo deve ser Imóvel Comercial")
    void tipoDeveSerComercial() {
        builder.definirTipo();
        assertEquals("Imóvel Comercial", builder.getLaudo().getTipoImovel());
    }

    @Test @DisplayName("Estrutura deve ser Ótimo")
    void estruturaDeveSerOtimo() {
        builder.avaliarEstrutura();
        assertEquals("Ótimo", builder.getLaudo().getCondicaoEstrutura());
    }

    @Test @DisplayName("Recomendação deve mencionar ABNT")
    void recomendacaoDeveConterABNT() {
        builder.avaliarInstalacoes();
        assertTrue(builder.getLaudo().getRecomendacoes().stream()
            .anyMatch(r -> r.contains("ABNT")));
    }

    @Test @DisplayName("Parecer deve ser Aprovado")
    void parecerDeveSerAprovado() {
        builder.emitirParecer();
        assertEquals("Aprovado", builder.getLaudo().getParecer());
    }

    @Test @DisplayName("Valor por m² deve ser o maior entre os tipos")
    void valorPorM2DeveSerMaior() {
        builder.preencherDadosGerais("Rod. X", "Eng.", 100.0, 2018);
        builder.estimarValor();
        assertEquals(1200000.0, builder.getLaudo().getValorEstimadoReais(), 0.01);
    }
}
