package com.example;

import com.example.laudo.*;
import com.example.vistoriador.Vistoriador;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Vistoriador — emissão de laudos")
class VistoriadorTest {

    private Vistoriador vistoriador;

    @BeforeEach
    void setUp() { vistoriador = new Vistoriador(); }

    @Test @DisplayName("Laudo completo de apartamento deve ter todos os campos")
    void laudoCompletoApartamento() {
        vistoriador.setBuilder(new LaudoApartamentoBuilder());
        var laudo = vistoriador.emitirLaudoCompleto("Rua A, 1", "Eng. X", 80.0, 2005);
        assertNotNull(laudo.getTipoImovel());
        assertNotNull(laudo.getCondicaoEstrutura());
        assertNotNull(laudo.getCondicaoInstalacoes());
        assertNotNull(laudo.getParecer());
        assertTrue(laudo.getValorEstimadoReais() > 0);
    }

    @Test @DisplayName("Laudo preliminar não deve ter instalações nem parecer")
    void laudoPreliminarNaoTemParecer() {
        vistoriador.setBuilder(new LaudoCasaBuilder());
        var laudo = vistoriador.emitirLaudoPreliminar("Rua B, 2", "Eng. Y", 120.0, 1995);
        assertNotNull(laudo.getCondicaoEstrutura());
        assertNull(laudo.getCondicaoInstalacoes());
        assertNull(laudo.getParecer());
        assertEquals(0.0, laudo.getValorEstimadoReais(), 0.001);
    }

    @Test @DisplayName("Deve preencher dados gerais corretamente")
    void dadosGeraisPreenchidos() {
        vistoriador.setBuilder(new LaudoComercialBuilder());
        var laudo = vistoriador.emitirLaudoCompleto("Av. Brasil, 500", "Eng. Z", 300.0, 2020);
        assertEquals("Av. Brasil, 500", laudo.getEnderecoCompleto());
        assertEquals("Eng. Z", laudo.getNomeVistoriador());
        assertEquals(300.0, laudo.getAreaM2(), 0.001);
        assertEquals(2020, laudo.getAnoConstucao());
    }

    @Test @DisplayName("Vistoriador pode trocar de builder entre laudos")
    void podeReutilizarVistoriadorComDiferentesBuilders() {
        vistoriador.setBuilder(new LaudoApartamentoBuilder());
        var apt = vistoriador.emitirLaudoCompleto("End A", "Eng", 60.0, 2010);

        vistoriador.setBuilder(new LaudoComercialBuilder());
        var com = vistoriador.emitirLaudoCompleto("End B", "Eng", 60.0, 2010);

        assertNotEquals(apt.getTipoImovel(), com.getTipoImovel());
        assertNotEquals(apt.getValorEstimadoReais(), com.getValorEstimadoReais(), 0.01);
    }

    @Test @DisplayName("toString deve conter dados principais")
    void toStringDeveConterDados() {
        vistoriador.setBuilder(new LaudoApartamentoBuilder());
        var laudo = vistoriador.emitirLaudoCompleto("Rua C, 10", "Eng. W", 90.0, 2015);
        String s = laudo.toString();
        assertTrue(s.contains("Rua C"));
        assertTrue(s.contains("Eng. W"));
        assertTrue(s.contains("Apartamento"));
    }
}
