package faculdade;

public class ConsertoNotebook extends OrdemServico implements Diagnosticavel {

    private static final double MAO_DE_OBRA = 140.00;
    private boolean backupNecessario;

    public ConsertoNotebook(int id, String cliente, String aparelho,
                            double valorPeca, boolean backupNecessario) {
        super(id, cliente, aparelho, valorPeca);
        this.backupNecessario = backupNecessario;
    }

    @Override
    public double calcularCusto() {
        return custoBase(MAO_DE_OBRA);
    }

    public String getAvisoBackup() {
        if (backupNecessario) {
            return "Avisar o cliente: fazer backup antes do reparo.";
        }
        return "Backup nao necessario.";
    }

    @Override
    public String emitirDiagnostico() {
        return "Notebook: verificacao de hardware e sistema. Taxa de diagnostico: R$ "
                + TAXA_DIAGNOSTICO;
    }

    @Override
    public String toString() {
        return "Notebook com peca de R$ " + String.format("%.2f", getValorPeca())
                + " (" + super.toString() + ")";
    }
}
