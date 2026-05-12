package com.example.builder;

/**
 * Builder concreto — monta um computador voltado para jogos.
 */
public class ComputadorGamerBuilder extends ComputadorBuilder {

    @Override
    public void buildCpu() {
        computador.setCpu("Intel Core i9-13900K");
    }

    @Override
    public void buildRam() {
        computador.setRamGB(32);
    }

    @Override
    public void buildArmazenamento() {
        computador.setArmazenamentoGB(2000);
    }

    @Override
    public void buildGpu() {
        computador.setGpu("NVIDIA RTX 4090");
    }

    @Override
    public void buildSistemaOperacional() {
        computador.setSistemaOperacional("Windows 11");
    }

    @Override
    public void buildRefrigeracao() {
        computador.setTemRefrigeracaoLiquida(true);
    }
}
