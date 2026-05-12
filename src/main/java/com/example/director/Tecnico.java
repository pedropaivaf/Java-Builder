package com.example.director;

import com.example.builder.ComputadorBuilder;
import com.example.model.Computador;

/**
 * Director — orquestra os passos do builder para montar configurações prontas.
 */
public class Tecnico {

    private ComputadorBuilder builder;

    public void setBuilder(ComputadorBuilder builder) {
        this.builder = builder;
    }

    public ComputadorBuilder getBuilder() {
        return builder;
    }

    /**
     * Monta o computador completo com todos os componentes.
     */
    public Computador montarComputadorCompleto() {
        builder.novoComputador();
        builder.buildCpu();
        builder.buildRam();
        builder.buildArmazenamento();
        builder.buildGpu();
        builder.buildSistemaOperacional();
        builder.buildRefrigeracao();
        return builder.getComputador();
    }

    /**
     * Monta apenas a configuração básica (sem GPU dedicada e sem refrigeração líquida).
     */
    public Computador montarComputadorBasico() {
        builder.novoComputador();
        builder.buildCpu();
        builder.buildRam();
        builder.buildArmazenamento();
        builder.buildSistemaOperacional();
        return builder.getComputador();
    }
}
