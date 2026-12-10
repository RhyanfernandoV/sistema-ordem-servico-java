package faculdade;

public class ConsertoCelular extends OrdemServico implements Diagnosticavel {

    private static final double MAO_DE_OBRA = 80.00;
    private boolean telaQuebrada;

    public ConsertoCelular(int id, String cliente, String aparelho,
                           double valorPeca, boolean telaQuebrada) {
        super(id, cliente, aparelho, valorPeca);
        this.telaQuebrada = telaQuebrada;
    }

    @Override
    public double calcularCusto() {
        return custoBase(MAO_DE_OBRA);
    }

    @Override
    public String emitirDiagnostico() {
        if (telaQuebrada) {
            return "Celular com tela quebrada. Taxa de diagnostico: R$ " + TAXA_DIAGNOSTICO;
        }
        return "Celular sem dano na tela. Taxa de diagnostico: R$ " + TAXA_DIAGNOSTICO;
    }

    @Override
    public String toString() {
        return "Celular com peca de R$ " + String.format("%.2f", getValorPeca())
                + " (" + super.toString() + ")";
    }
}
