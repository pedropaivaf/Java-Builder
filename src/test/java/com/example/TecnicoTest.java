package com.example;

import com.example.laudo.*;
import com.example.vistoriador.Vistoriador;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Vistoriador — cenários do diretor")
class TecnicoTest {

    @Test @DisplayName("Deve emitir laudo apartamento com dados completos")
    void laudoApartamentoCompleto() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoApartamentoBuilder());
        var laudo = v.emitirLaudoCompleto("Rua Nova, 10", "Eng. A", 65.0, 2012);
        assertNotNull(laudo.getParecer());
        assertTrue(laudo.getValorEstimadoReais() > 0);
        assertNotNull(laudo.getDataVistoria());
    }

    @Test @DisplayName("Laudo comercial completo deve ter parecer Aprovado")
    void laudoComercialAprovado() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoComercialBuilder());
        var laudo = v.emitirLaudoCompleto("End D", "Eng. B", 400.0, 2019);
        assertEquals("Aprovado", laudo.getParecer());
    }

    @Test @DisplayName("Preliminar não deve ter valor estimado")
    void preliminarSemValor() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoApartamentoBuilder());
        var laudo = v.emitirLaudoPreliminar("End E", "Eng. C", 55.0, 2008);
        assertEquals(0.0, laudo.getValorEstimadoReais(), 0.001);
    }

    @Test @DisplayName("Cada montagem deve retornar instância nova")
    void instanciasIndependentes() {
        Vistoriador v = new Vistoriador();
        v.setBuilder(new LaudoCasaBuilder());
        var l1 = v.emitirLaudoCompleto("A", "Eng", 100.0, 2000);
        var l2 = v.emitirLaudoCompleto("B", "Eng", 150.0, 2005);
        assertNotSame(l1, l2);
        assertNotEquals(l1.getAreaM2(), l2.getAreaM2(), 0.001);
    }

    @Test @DisplayName("Builder pode ser reutilizado pelo Vistoriador")
    void builderReutilizavel() {
        Vistoriador v = new Vistoriador();
        LaudoApartamentoBuilder b = new LaudoApartamentoBuilder();
        v.setBuilder(b);
        var l1 = v.emitirLaudoCompleto("End 1", "Eng", 70.0, 2010);
        var l2 = v.emitirLaudoCompleto("End 2", "Eng", 90.0, 2015);
        assertNotEquals(l1.getAreaM2(), l2.getAreaM2(), 0.001);
    }
}
