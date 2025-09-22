package modelo;

public class Terreno extends Financiamento {
    private static final long serialVersionUID = 1L;
    private static final double ACRESCIMO_RISCO = 0.02;
    private String tipoZona;
    
    public Terreno(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, String tipoZona) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.tipoZona = tipoZona;
    }
    
    @Override
    public double calcularPagamentoMensal() {
        double parcela = calcularPagamentoMensalBase();
        return parcela * (1 + ACRESCIMO_RISCO);
    }
    
    @Override
    public void mostrarDadosFinanciamento() {
        System.out.println("=== Dados do Financiamento - TERRENO ===");
        System.out.printf("Valor do imóvel: R$ %.2f%n", valorImovel);
        System.out.printf("Prazo do financiamento: %d anos%n", prazoFinanciamento);
        System.out.printf("Taxa de juros anual: %.2f%%%n", taxaJurosAnual * 100);
        System.out.printf("Tipo de zona: %s%n", tipoZona);
        System.out.printf("Acréscimo por risco de inadimplência: %.1f%%%n", ACRESCIMO_RISCO * 100);
        System.out.printf("Pagamento mensal: R$ %.2f%n", calcularPagamentoMensal());
        System.out.printf("Total a ser pago: R$ %.2f%n", calcularTotalPagamento());
        System.out.printf("Total de juros: R$ %.2f%n", calcularTotalPagamento() - valorImovel);
    }
    
    public String getTipoZona() {
        return tipoZona;
    }
}