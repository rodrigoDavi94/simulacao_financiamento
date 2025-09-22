package modelo;

public class Apartamento extends Financiamento {
    private static final long serialVersionUID = 1L;
    private int vagasGaragem;
    private int numeroAndar;
    
    public Apartamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, int vagasGaragem, int numeroAndar) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.vagasGaragem = vagasGaragem;
        this.numeroAndar = numeroAndar;
    }
    
    @Override
    public double calcularPagamentoMensal() {
        double taxaMensal = taxaJurosAnual / 12;
        
        int meses = prazoFinanciamento * 12;
        
        double fator = Math.pow(1 + taxaMensal, meses);
        return (valorImovel * taxaMensal * fator) / (fator - 1);
    }
    
    @Override
    public void mostrarDadosFinanciamento() {
        System.out.println("=== Dados do Financiamento - APARTAMENTO (Sistema PRICE) ===");
        System.out.printf("Valor do imóvel: R$ %.2f%n", valorImovel);
        System.out.printf("Prazo do financiamento: %d anos%n", prazoFinanciamento);
        System.out.printf("Taxa de juros anual: %.2f%%%n", taxaJurosAnual * 100);
        System.out.printf("Número de vagas na garagem: %d%n", vagasGaragem);
        System.out.printf("Número do andar: %d%n", numeroAndar);
        System.out.printf("Sistema de amortização: PRICE%n");
        System.out.printf("Pagamento mensal: R$ %.2f%n", calcularPagamentoMensal());
        System.out.printf("Total a ser pago: R$ %.2f%n", calcularTotalPagamento());
        System.out.printf("Total de juros: R$ %.2f%n", calcularTotalPagamento() - valorImovel);
    }
    

    public int getVagasGaragem() {
        return vagasGaragem;
    }
    
    public int getNumeroAndar() {
        return numeroAndar;
    }
}