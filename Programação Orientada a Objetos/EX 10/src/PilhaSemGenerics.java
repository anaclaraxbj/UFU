import java.util.ArrayList;
import java.util.List;

class PilhaSemGenerics {
    private List<Object> elementos = new ArrayList<>();

    public void push(Object item) {
        elementos.add(item);
    }

    public Object pop() {
        if (isEmpty()) {
            throw new RuntimeException("A pilha está vazia.");
        }
        return elementos.remove(elementos.size() - 1);
    }

    public boolean isEmpty() {
        return elementos.isEmpty();
    }
}
