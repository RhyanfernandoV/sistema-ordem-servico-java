package faculdade;



import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
    

        ArrayList<OrdemServico> ordens = new ArrayList<>();
        ordens.add(new ConsertoCelular(1, "Pedro", "Galaxy A54", 100.00, true));
        ordens.add(new ConsertoNotebook(2, "Maria", "Dell Inspiron", 100.00, true));
        
        double valor = -50.00;

        if (valor < 0) {
        System.out.println("Entrada invalida rejeitada.");
        } else {
            new ConsertoCelular(3, "Joao", "iPhone", valor, false);
        }

        for (OrdemServico os : ordens) {
            
            System.out.println(os + ": R$ " + String.format("%.2f", os.calcularCusto()));

            if (os instanceof Diagnosticavel) {
                Diagnosticavel d = (Diagnosticavel) os;
                System.out.println("  " + d.emitirDiagnostico());
            }
            if (os instanceof ConsertoNotebook) {
                ConsertoNotebook n = (ConsertoNotebook) os;
                System.out.println("  " + n.getAvisoBackup());
            }
        }

        System.out.println("Taxa de diagnostico: R$ " + OrdemServico.TAXA_DIAGNOSTICO);
        System.out.println("Objetos processados: " + OrdemServico.getTotalObjetos());

        
        
    }
}
