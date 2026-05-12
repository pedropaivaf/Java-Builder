package com.example.builder;

/**
 * Builder concreto — monta um computador para uso corporativo/escritório.
 */
public class ComputadorEscritorioBuilder extends ComputadorBuilder {

    @Override
    public void buildCpu() {
        computador.setCpu("Intel Core i5-12400");
    }

    @Override
    public void buildRam() {
        computador.setRamGB(16);
    }

    @Override
    public void buildArmazenamento() {
        computador.setArmazenamentoGB(500);
    }

    @Override
    public void buildGpu() {
        computador.setGpu("Intel UHD Graphics 730");
    }

    @Override
    public void buildSistemaOperacional() {
        computador.setSistemaOperacional("Windows 11 Pro");
    }

    @Override
    public void buildRefrigeracao() {
        computador.setTemRefrigeracaoLiquida(false);
    }
}
