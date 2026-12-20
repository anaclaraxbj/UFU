package EstruturadeDados;
import java.util.*;

public class Fila {
    private Queue<Integer> fila = new LinkedList<>();

    public void inserir(int p) {
        fila.add(p);
    }

    public Integer remover() {
        return fila.poll();
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public Integer olharFrente() {
        return fila.peek();
    }
}