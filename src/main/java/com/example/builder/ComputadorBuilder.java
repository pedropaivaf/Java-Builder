package com.example.builder;

import com.example.model.Computador;

/**
 * Builder abstrato — define os passos de montagem de um Computador.
 */
public abstract class ComputadorBuilder {

    protected Computador computador;

    public void novoComputador() {
        this.computador = new Computador();
    }

    public Computador getComputador() {
        return computador;
    }

    public abstract void buildCpu();
    public abstract void buildRam();
    public abstract void buildArmazenamento();
    public abstract void buildGpu();
    public abstract void buildSistemaOperacional();
    public abstract void buildRefrigeracao();
}
