package Cliente;
import EstruturadeDados.Pilha;
import EstruturadeDados.Fila;
import java.util.*;

public class TesteSemInteração {

    public static void main(String[] args) {

        System.out.println("=PILHA=");
        Pilha minhaPilha = new Pilha();

        System.out.println("Empilhando: 10, 20, 30...");
        minhaPilha.empilhar(10);
        minhaPilha.empilhar(20);
        minhaPilha.empilhar(30);

        System.out.println("Quem está no topo? " + minhaPilha.olharTopo()); // Deve ser 30

        System.out.println("Tirando da pilha: " + minhaPilha.desempilhar()); // Sai 30
        System.out.println("Tirando da pilha: " + minhaPilha.desempilhar()); // Sai 20
        System.out.println("Tirando da pilha: " + minhaPilha.desempilhar()); // Sai 10

        System.out.println("=FILA=");
        Fila minhaFila = new Fila();

        System.out.println("Entrando na fila: 10, 20, 30...");
        minhaFila.inserir(10);
        minhaFila.inserir(20);
        minhaFila.inserir(30);

        System.out.println("Quem é o primeiro da fila? " + minhaFila.olharFrente()); // Deve ser 10

        System.out.println("Saindo da fila: " + minhaFila.remover()); // Sai 10
        System.out.println("Saindo da fila: " + minhaFila.remover()); // Sai 20
        System.out.println("Saindo da fila: " + minhaFila.remover()); // Sai 30

    }
}