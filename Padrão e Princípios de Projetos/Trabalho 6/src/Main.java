class Vendedor {
    private String nome;
    private static Vendedor instancia;

    private Vendedor() {
    }

    public static Vendedor getInstance() {
        if (instancia == null) {
            instancia = new Vendedor();
        }
        return instancia;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void exibir() {
        System.out.println("Nome: " + nome);
    }
}
public class Main {
    public static void main(String[] args) {
        Vendedor vendedor = Vendedor.getInstance();
        vendedor.setNome("Vendedor Auto");
        Vendedor vendedor2 = Vendedor.getInstance();
        vendedor2.exibir();
        boolean resultado = (vendedor2 == vendedor);
        System.out.println("Resultado: " + resultado);
        }
    }
