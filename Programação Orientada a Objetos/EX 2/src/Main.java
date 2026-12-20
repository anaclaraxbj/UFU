import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       ContaCorrente c  = new ContaCorrente();
       c.cliente= "Ana";
       c.saldo= 5500;
       c.clienteespecial = true;
       Scanner sc = new Scanner(System.in);
        ContaCorrente c2 = new ContaCorrente();
        c2.cliente= "Amanda";
        c2.saldo= sc.nextDouble();
        c2.clienteespecial = false;

        System.out.println("---CLIENTE 1---" + c.cliente);
        c.retornarvalor();
        double n = 200;
        c.deposita(n);
        System.out.println("Deposito de " + n + " reais");
        c.retornarvalor();
        double x= 600;
        c.saque(x);
     if(c.clienteespecial == true || c.saldo >= x) {
      System.out.println("Saque de " + x + " reais");
     }
     else{
      System.out.println("Nao eh possivel fazer o saque");
     }
        c.retornarvalor();
        double a =20;
        c.transferir(a,c2);
     if( c.clienteespecial == true || c.saldo >= a) {
      System.out.println("Transferencia de " + a + " reais para a " + c2.cliente);
     }
     else{
      System.out.println("Nao eh possivel fazer a transferencia");
     }
        c.retornarvalor();

        System.out.println("-");

        System.out.println("---CLIENTE 2---" + c2.cliente);
        c2.retornarvalor();
        n = 20;
        c2.deposita(n);
        System.out.println("Deposito de "+ n + " reais");
        x= 600;
        c2.retornarvalor();
        c2.saque(x);
     if( c2.clienteespecial == true || c2.saldo >= x) {
      System.out.println("Saque de " + x + " reais");
     }
     else{
      System.out.println("Nao eh possivel fazer o saque");
     }
        c2.retornarvalor();
        a =20;
        c2.transferir(a,c);
        if( c2.clienteespecial == true || c2.saldo >= a) {
         System.out.println("Transferencia de " + a + " reais para a " + c.cliente);
        }
        else{
         System.out.println("Nao eh possivel fazer a transferencia");
     }
        c2.retornarvalor();
    }
}