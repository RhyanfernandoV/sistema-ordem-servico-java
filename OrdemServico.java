package faculdade;
public abstract class OrdemServico {

    public static final double TAXA_DIAGNOSTICO = 30.00;
    private static int totalObjetos = 0;

    private int id;
    private String cliente;
    private String aparelho;
    private double valorPeca;

    public OrdemServico(int id, String cliente, String aparelho, double valorPeca) {
        if (id <= 0) {
            System.out.println("Id invalido");
        }
        if (cliente == null || cliente.trim().isEmpty()) {
           System.out.println("Cliente invalido");
        }
        if (aparelho == null || aparelho.trim().isEmpty()) {
            System.out.println("Aparelho invalido");
        }
        if (valorPeca < 0) {
            System.out.println("Valor da peca invalido");
        }
        else {
        this.id = id;
        this.cliente = cliente;
        this.aparelho = aparelho;
        this.valorPeca = valorPeca;
        totalObjetos++;
        }
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getAparelho() {
        return aparelho;
    }

    public double getValorPeca() {
        return valorPeca;
    }

    public void setValorPeca(double valorPeca) {
        if (valorPeca < 0) {
           System.out.println("Valor da peça inválido.");
        }
        else this.valorPeca = valorPeca;
    }

    public static int getTotalObjetos() {
        return totalObjetos;
    }

    
    protected double custoBase(double maoDeObra) {
        return valorPeca + maoDeObra;
    }

    public abstract double calcularCusto();

    @Override
    public String toString() {
        return "OS " + id + " - " + cliente + " - " + aparelho;
    }
}
