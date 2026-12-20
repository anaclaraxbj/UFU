
import java.util.ArrayList;
import java.util.List;

public abstract class ArenaRPG {

    private List<Personagem> personagens = new ArrayList<>();

    // Factory Method
    protected abstract Personagem criarPersonagem(String tipo, String nome);

    // Template Method
    public final void iniciarCombate() {
        exibirAbertura();
        executarRitual();
        executarAtaques();
        exibirEncerramento();
    }

    public Personagem adicionarPersonagem(String tipo, String nome) {
        Personagem p = criarPersonagem(tipo, nome);
        personagens.add(p);
        return p;
    }

    public void exibirAbertura() {
        System.out.println("Iniciando Arena!");
    }

    public abstract void executarRitual();

    public void exibirEncerramento() {
        System.out.println("Encerrando Arena!");
    }

    public void executarAtaques() {
        for (Personagem p : personagens) {
            p.atacar();
        }
    }
}
