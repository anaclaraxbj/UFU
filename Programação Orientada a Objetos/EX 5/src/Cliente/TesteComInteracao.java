package Cliente;

import EstruturadeDados.Pilha;
import EstruturadeDados.Fila;
import java.util.Scanner;

public class TesteComInteracao {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Pilha minhaPilha = new Pilha();
        Fila minhaFila = new Fila();

        System.out.println("= Cadastrando Números =");

        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = leitor.nextInt();
            System.out.println("Quem está no topo? " + minhaPilha.olharTopo());
            minhaPilha.empilhar(numero);
            System.out.println("Quem está na frente? " + minhaFila.olharFrente());
            minhaFila.inserir(numero);
        }

        System.out.println("\n==FILA=");
        while (!minhaFila.estaVazia()) {
            System.out.println("Removido da Fila: " + minhaFila.remover());
        }

        System.out.println("\n=PILHA=");
        while (!minhaPilha.estaVazia()) {
            System.out.println("Desempilhado da Pilha: " + minhaPilha.desempilhar());
        }

        leitor.close();
    }
}