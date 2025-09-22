package modelo;


public class AumentoMaiorDoQueJurosException extends Exception {
    
    private double valorAumento;
    private double metadeJuros;
    

    public AumentoMaiorDoQueJurosException() {
        super("O valor do acréscimo é maior do que a metade dos juros da mensalidade.");
    }
    
    public AumentoMaiorDoQueJurosException(String mensagem) {
        super(mensagem);
    }
    
    public AumentoMaiorDoQueJurosException(double valorAumento, double metadeJuros) {
        super(String.format("Acréscimo de R$ %.2f é maior que a metade dos juros (R$ %.2f). " +
                           "O acréscimo não pode exceder 50%% dos juros.", 
                           valorAumento, metadeJuros));
        this.valorAumento = valorAumento;
        this.metadeJuros = metadeJuros;
    }
    
    public AumentoMaiorDoQueJurosException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
    
    public double getValorAumento() {
        return valorAumento;
    }
    
    public double getMetadeJuros() {
        return metadeJuros;
    }
}