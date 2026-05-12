package com.example;

import com.example.laudo.*;
import com.example.vistoriador.Vistoriador;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Vistoria — Integração entre tipos de imóvel")
class BuilderIntegrationTest {

    @Test @DisplayName("Comercial deve ter valor por m² maior que casa")
    void comercialValorMaiorQueCasa() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoComercialBuilder());
        var com = v.emitirLaudoCompleto("End A", "Eng", 100.0, 2018);

        v.setBuilder(new LaudoCasaBuilder());
        var casa = v.emitirLaudoCompleto("End B", "Eng", 100.0, 2018);

        assertTrue(com.getValorEstimadoReais() > casa.getValorEstimadoReais());
    }

    @Test @DisplayName("Laudo completo deve ter data de vistoria preenchida")
    void laudoCompletoTemData() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoApartamentoBuilder());
        var laudo = v.emitirLaudoCompleto("End", "Eng", 80.0, 2010);
        assertNotNull(laudo.getDataVistoria());
    }

    @Test @DisplayName("Todos os tipos devem ter pelo menos uma recomendação")
    void todosOsTiposTêmRecomendacoes() {
        Vistoriador v = new Vistoriador();
        for (LaudoVistoriaBuilder b : new LaudoVistoriaBuilder[]{
                new LaudoApartamentoBuilder(), new LaudoCasaBuilder(), new LaudoComercialBuilder()}) {
            v.setBuilder(b);
            var laudo = v.emitirLaudoCompleto("End", "Eng", 100.0, 2010);
            assertFalse(laudo.getRecomendacoes().isEmpty(), "Tipo deve ter recomendações: " + laudo.getTipoImovel());
        }
    }

    @Test @DisplayName("Três laudos distintos devem ter valores diferentes")
    void laudosDistintosTemValoresDiferentes() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoApartamentoBuilder());
        double apt = v.emitirLaudoCompleto("E", "Eng", 100.0, 2010).getValorEstimadoReais();
        v.setBuilder(new LaudoCasaBuilder());
        double casa = v.emitirLaudoCompleto("E", "Eng", 100.0, 2010).getValorEstimadoReais();
        v.setBuilder(new LaudoComercialBuilder());
        double com = v.emitirLaudoCompleto("E", "Eng", 100.0, 2010).getValorEstimadoReais();
        assertNotEquals(apt, casa, 0.01);
        assertNotEquals(casa, com, 0.01);
    }

    @Test @DisplayName("Laudo preliminar deve ter área preenchida mas sem parecer")
    void laudoPreliminarParcial() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoCasaBuilder());
        var laudo = v.emitirLaudoPreliminar("End", "Eng", 200.0, 2000);
        assertEquals(200.0, laudo.getAreaM2(), 0.001);
        assertNull(laudo.getParecer());
    }
}
