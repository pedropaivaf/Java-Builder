package com.example;

import com.example.laudo.LaudoCasaBuilder;
import com.example.vistoriador.Vistoriador;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Casa — Cenários adicionais de vistoria")
class ComputadorEscritorioBuilderTest {

    @Test @DisplayName("Casa de 1998 deve ter estrutura Regular")
    void casaAntigaEstruturaRegular() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoCasaBuilder());
        var laudo = v.emitirLaudoCompleto("Rua Velha, 1", "Eng.", 150.0, 1998);
        assertEquals("Regular", laudo.getCondicaoEstrutura());
    }

    @Test @DisplayName("Valor de casa 250m² deve ser maior que 200m²")
    void casaMaiorValorMaior() {
        LaudoCasaBuilder b = new LaudoCasaBuilder();
        b.novoLaudo(); b.preencherDadosGerais("X", "Eng", 250.0, 2000); b.estimarValor();
        double val250 = b.getLaudo().getValorEstimadoReais();
        b.novoLaudo(); b.preencherDadosGerais("X", "Eng", 200.0, 2000); b.estimarValor();
        double val200 = b.getLaudo().getValorEstimadoReais();
        assertTrue(val250 > val200);
    }

    @Test @DisplayName("Casa deve ter instalações avaliadas como Regular")
    void casaInstalacoesRegular() {
        LaudoCasaBuilder b = new LaudoCasaBuilder();
        b.novoLaudo();
        b.avaliarInstalacoes();
        assertEquals("Regular", b.getLaudo().getCondicaoInstalacoes());
    }

    @Test @DisplayName("Recomendação de casa deve mencionar fiação")
    void casaRecomendacaoFiacao() {
        LaudoCasaBuilder b = new LaudoCasaBuilder();
        b.novoLaudo();
        b.avaliarInstalacoes();
        assertTrue(b.getLaudo().getRecomendacoes().stream().anyMatch(r -> r.contains("fiação") || r.contains("elétrica")));
    }

    @Test @DisplayName("Laudo de casa deve ter ano de construção correto")
    void anoConstrucaoCorreto() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoCasaBuilder());
        var laudo = v.emitirLaudoCompleto("End", "Eng", 100.0, 1985);
        assertEquals(1985, laudo.getAnoConstucao());
    }

    @Test @DisplayName("Laudo de casa deve ter endereço preenchido")
    void enderecoCorreto() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoCasaBuilder());
        var laudo = v.emitirLaudoCompleto("Alameda Santos, 900", "Eng.", 80.0, 2002);
        assertEquals("Alameda Santos, 900", laudo.getEnderecoCompleto());
    }
}
