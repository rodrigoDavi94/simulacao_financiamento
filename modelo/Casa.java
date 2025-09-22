package modelo;

public class Casa extends Financiamento {
    private static final long serialVersionUID = 1L;
    private static final double VALOR_SEGURO_OBRIGATORIO = 80.0;
    private double areaContruida;
    private double tamanhoTerreno;
    
    public Casa(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, double areaContruida, double tamanhoTerreno) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.areaContruida = areaContruida;
        this.tamanhoTerreno = tamanhoTerreno;
    }
    
    @Override
    public double calcularPagamentoMensal() {
        try {
            double parcela = calcularPagamentoMensalBase();
            
            double taxaMensal = taxaJurosAnual / 12;
            double jurosMensal = valorImovel * taxaMensal;
            double metadeJuros = jurosMensal / 2;
            
            if (VALOR_SEGURO_OBRIGATORIO > metadeJuros) {
                throw new AumentoMaiorDoQueJurosException(VALOR_SEGURO_OBRIGATORIO, metadeJuros);
            }
            
            return parcela + VALOR_SEGURO_OBRIGATORIO;
            
        } catch (AumentoMaiorDoQueJurosException e) {
            throw new RuntimeException("Erro no cálculo do financiamento da casa: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void mostrarDadosFinanciamento() {
        System.out.println("=== Dados do Financiamento - CASA ===");
        System.out.printf("Valor do imóvel: R$ %.2f%n", valorImovel);
        System.out.printf("Prazo do financiamento: %d anos%n", prazoFinanciamento);
        System.out.printf("Taxa de juros anual: %.2f%%%n", taxaJurosAnual * 100);
        System.out.printf("Área construída: %.2f m²%n", areaContruida);
        System.out.printf("Tamanho do terreno: %.2f m²%n", tamanhoTerreno);
        System.out.printf("Valor do seguro obrigatório: R$ %.2f%n", VALOR_SEGURO_OBRIGATORIO);
        System.out.printf("Pagamento mensal: R$ %.2f%n", calcularPagamentoMensal());
        System.out.printf("Total a ser pago: R$ %.2f%n", calcularTotalPagamento());
        System.out.printf("Total de juros: R$ %.2f%n", calcularTotalPagamento() - valorImovel);
    }
    
    public double getAreaContruida() {
        return areaContruida;
    }
    
    public double getTamanhoTerreno() {
        return tamanhoTerreno;
    }
}