package modelo;

import java.io.Serializable;

public abstract class Financiamento implements Serializable {
    private static final long serialVersionUID = 1L;
    protected double valorImovel;
    protected int prazoFinanciamento;
    protected double taxaJurosAnual;
    
    public Financiamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual) {
        this.valorImovel = valorImovel;
        this.prazoFinanciamento = prazoFinanciamento;
        this.taxaJurosAnual = taxaJurosAnual;
    }
    
    protected double calcularPagamentoMensalBase() {
        double taxaMensal = taxaJurosAnual / 12;
        int numeroParcelas = prazoFinanciamento * 12;
        
        double fator = Math.pow(1 + taxaMensal, numeroParcelas);
        return valorImovel * (taxaMensal * fator) / (fator - 1);
    }
    
    public abstract double calcularPagamentoMensal();
    
    public double calcularTotalPagamento() {
        return calcularPagamentoMensal() * prazoFinanciamento * 12;
    }
    
    public abstract void mostrarDadosFinanciamento();
    
    public double getValorImovel() {
        return valorImovel;
    }
    
    public int getPrazoFinanciamento() {
        return prazoFinanciamento;
    }
    
    public double getTaxaJurosAnual() {
        return taxaJurosAnual;
    }
}