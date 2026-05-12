package com.example.laudo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Laudo de vistoria imobiliária — objeto complexo com múltiplas seções.
 * Instanciado exclusivamente pelo LaudoVistoriaBuilder.
 */
public class LaudoVistoria {

    private String enderecoCompleto;
    private String tipoImovel;
    private String nomeVistoriador;
    private LocalDate dataVistoria;
    private double areaM2;
    private int anoConstucao;
    private String condicaoEstrutura;   // Ótimo | Bom | Regular | Ruim
    private String condicaoInstalacoes; // Ótimo | Bom | Regular | Ruim
    private double valorEstimadoReais;
    private String parecer;             // Aprovado | Reprovado | Aprovado com Ressalvas
    private final List<String> recomendacoes = new ArrayList<>();

    LaudoVistoria() {}

    void setEnderecoCompleto(String v)   { this.enderecoCompleto = v; }
    void setTipoImovel(String v)         { this.tipoImovel = v; }
    void setNomeVistoriador(String v)    { this.nomeVistoriador = v; }
    void setDataVistoria(LocalDate v)    { this.dataVistoria = v; }
    void setAreaM2(double v)             { this.areaM2 = v; }
    void setAnoConstucao(int v)          { this.anoConstucao = v; }
    void setCondicaoEstrutura(String v)  { this.condicaoEstrutura = v; }
    void setCondicaoInstalacoes(String v){ this.condicaoInstalacoes = v; }
    void setValorEstimadoReais(double v) { this.valorEstimadoReais = v; }
    void setParecer(String v)            { this.parecer = v; }
    void addRecomendacao(String rec)     { this.recomendacoes.add(rec); }

    public String getEnderecoCompleto()    { return enderecoCompleto; }
    public String getTipoImovel()          { return tipoImovel; }
    public String getNomeVistoriador()     { return nomeVistoriador; }
    public LocalDate getDataVistoria()     { return dataVistoria; }
    public double getAreaM2()              { return areaM2; }
    public int getAnoConstucao()           { return anoConstucao; }
    public String getCondicaoEstrutura()   { return condicaoEstrutura; }
    public String getCondicaoInstalacoes() { return condicaoInstalacoes; }
    public double getValorEstimadoReais()  { return valorEstimadoReais; }
    public String getParecer()             { return parecer; }
    public List<String> getRecomendacoes() { return Collections.unmodifiableList(recomendacoes); }

    @Override
    public String toString() {
        return "LAUDO DE VISTORIA\n"
            + "Imóvel: " + tipoImovel + " — " + enderecoCompleto + "\n"
            + "Data: " + dataVistoria + " | Vistoriador: " + nomeVistoriador + "\n"
            + "Área: " + areaM2 + " m² | Ano construção: " + anoConstucao + "\n"
            + "Estrutura: " + condicaoEstrutura + " | Instalações: " + condicaoInstalacoes + "\n"
            + "Valor estimado: R$ " + valorEstimadoReais + "\n"
            + "Parecer: " + parecer + "\n"
            + "Recomendações: " + recomendacoes;
    }
}
