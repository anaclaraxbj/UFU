import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cliente p1  = new Cliente();
        p1.nome= "Ana";
        p1.endereço= "Rua José Pires Defensor";

        ContaCorrente c1  = new ContaCorrente();
        c1.pessoa= p1;
        c1.saldo = 34000;
        c1.clienteespecial = true;

        Cliente p2  = new Cliente();
        p2.nome= "Bruno";
        p2.endereço= "Rua dos Bobos";

        ContaCorrente c2 = new ContaCorrente();
        c2.pessoa= p2;
        c2.saldo= 500;
        c2.clienteespecial = false;
        double valorb= 350;
        double valorx= 7000;

        c1.deposita(valorb);
        c1.saque(valorx);
        c1.transferir(valorb, c2);
        c1.imprimir();

        c2.deposita(valorb);
        c2.saque(valorx);
        c2.transferir(valorb, c2);
        c2.imprimir();
    }
}