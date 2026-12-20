import java.util.ArrayList;
import java.util.List;

class Banco {
    private String nome;
    private List<ContaCorrente> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public String getNome() { return nome; }

    public void adicionarConta(ContaCorrente conta) {
        contas.add(conta);
    }

    public ContaCorrente buscarConta(int numero) {
        for (ContaCorrente c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }
}
