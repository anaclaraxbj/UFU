import java.util.ArrayList;
import java.util.List;

public class ArenaRPG {
    private FabricaPersonagens fabrica;
    private List<Personagem> personagens = new ArrayList<>();

    public ArenaRPG(FabricaPersonagens fabrica) {
        this.fabrica = fabrica;
    }

    public Personagem adicionarPersonagem(String tipo, String nome) {
        Personagem personagem = fabrica.criarPersonagem(tipo, nome);
        if (personagem != null) {
            personagens.add(personagem);
        }
        return personagem;
    }

    public void executarAtaques() {
        for (Personagem p : personagens) {
            p.atacar();
        }
    }
}
