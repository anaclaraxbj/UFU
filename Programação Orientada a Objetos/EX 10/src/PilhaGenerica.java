import java.util.ArrayList;
import java.util.List;

class PilhaGenerica<T> {
    private List<T> elementos = new ArrayList<>();

    public void push(T item) {
        elementos.add(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("A pilha está vazia.");
        }
        return elementos.remove(elementos.size() - 1);
    }

    public boolean isEmpty() {
        return elementos.isEmpty();
    }
}
