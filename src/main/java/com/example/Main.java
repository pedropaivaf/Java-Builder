package com.example;

import com.example.laudo.*;
import com.example.vistoriador.Vistoriador;

public class Main {
    public static void main(String[] args) {
        Vistoriador eng = new Vistoriador();

        eng.setBuilder(new LaudoApartamentoBuilder());
        var apt = eng.emitirLaudoCompleto("Rua das Flores, 300, Apto 52", "Eng. Carlos Silva", 78.5, 2010);
        System.out.println(apt);

        System.out.println("\n---\n");

        eng.setBuilder(new LaudoCasaBuilder());
        var casa = eng.emitirLaudoCompleto("Av. Paulista, 1200, Casa B", "Eng. Ana Souza", 160.0, 1998);
        System.out.println(casa);

        System.out.println("\n---\n");

        eng.setBuilder(new LaudoComercialBuilder());
        var comercial = eng.emitirLaudoCompleto("Rod. BR-116, km 23, Galpão 4", "Eng. Pedro Lima", 450.0, 2018);
        System.out.println(comercial);
    }
}
