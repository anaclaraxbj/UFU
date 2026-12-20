package EstruturadeDados;
import java.util.*;

public class Pilha {
    private List<Integer> pilha = new ArrayList<>();

    public void empilhar(int p) {
        pilha.add(p);
    }

    public Integer desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: A pilha está vazia!");
            return null;
        } else {
            int topo = pilha.size() - 1;
            return pilha.remove(topo);
        }
    }

    public boolean estaVazia() {
        return pilha.isEmpty();
    }

    public Integer olharTopo() {
        if (estaVazia()) {
            return null;
        }
        return pilha.get(pilha.size() - 1);
    }
}