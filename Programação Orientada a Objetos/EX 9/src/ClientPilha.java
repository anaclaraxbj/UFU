import java.util.EmptyStackException;

public class ClientPilha {
    public static void main(String[] args) {
        Pilha<Integer> pilha = new Pilha<>();
        try {
            pilha.pop();
        } catch (EmptyStackException e) {
            System.out.println("Erro: Tentativa de desempilhar uma pilha vazia.");
        }
    }
}