import java.util.ArrayList;
import java.util.List;

public class Vendedor {

    // ===== Singleton (lazy) =====
    private static Vendedor instancia;

    private String nome;
    private String endereco;
    private String email;

    private EstrategiaDesconto estrategia;
    private List<ObservadorVenda> observadores = new ArrayList<>();

    private String ultimoVeiculoVendido;
    private double ultimoPrecoFinal;

    private Vendedor() {
        System.out.println("Inicializando vendedor...");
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

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void exibir() {
        System.out.println("Vendedor: " + nome + " | " + endereco + " | " + email);
    }

    // ===== Strategy =====
    public void setEstrategia(EstrategiaDesconto estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularPrecoFinal(double preco) {
        return estrategia.calcular(preco);
    }

    // ===== Observer =====
    public void adicionarObservador(ObservadorVenda o) {
        observadores.add(o);
    }

    public void removerObservador(ObservadorVenda o) {
        observadores.remove(o);
    }

    public void notificarObservadores() {
        for (ObservadorVenda o : observadores) {
            o.atualizar();
        }
    }

    public String getUltimoVeiculoVendido() {
        return ultimoVeiculoVendido;
    }

    public double getUltimoPrecoFinal() {
        return ultimoPrecoFinal;
    }

    // Recebe o preco JA calculado; apenas registra e notifica
    public void concluirVenda(String veiculo, double precoFinal) {
        this.ultimoVeiculoVendido = veiculo;
        this.ultimoPrecoFinal = precoFinal;

        System.out.println("Venda registrada: " + veiculo + " - preco final: " + precoFinal);

        notificarObservadores();
    }
}
