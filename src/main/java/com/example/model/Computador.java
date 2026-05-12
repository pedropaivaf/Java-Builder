package com.example.model;

/**
 * Produto final do padrão Builder.
 * Representa um computador montado com todas as suas peças.
 */
public class Computador {

    private String cpu;
    private int ramGB;
    private int armazenamentoGB;
    private String gpu;
    private String sistemaOperacional;
    private boolean temRefrigeracaoLiquida;

    public Computador() {}

    public void setCpu(String cpu) { this.cpu = cpu; }
    public void setRamGB(int ramGB) { this.ramGB = ramGB; }
    public void setArmazenamentoGB(int armazenamentoGB) { this.armazenamentoGB = armazenamentoGB; }
    public void setGpu(String gpu) { this.gpu = gpu; }
    public void setSistemaOperacional(String so) { this.sistemaOperacional = so; }
    public void setTemRefrigeracaoLiquida(boolean v) { this.temRefrigeracaoLiquida = v; }

    public String getCpu() { return cpu; }
    public int getRamGB() { return ramGB; }
    public int getArmazenamentoGB() { return armazenamentoGB; }
    public String getGpu() { return gpu; }
    public String getSistemaOperacional() { return sistemaOperacional; }
    public boolean temRefrigeracaoLiquida() { return temRefrigeracaoLiquida; }

    @Override
    public String toString() {
        return "Computador{cpu='" + cpu + "', ram=" + ramGB + "GB, armazenamento=" + armazenamentoGB
            + "GB, gpu='" + gpu + "', so='" + sistemaOperacional + "', refrigeracao=" + temRefrigeracaoLiquida + "}";
    }
}
