import java.util.Scanner;

public class ProgramaConta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Conta conta = new Conta(500.0);

        try {
            System.out.print("Digite o valor para depósito: ");
            double valorDeposito = scanner.nextDouble();
            conta.depositar(valorDeposito);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: Não é permitido depositar valores negativos.");
        }

        try {
            System.out.print("Digite o valor para saque: ");
            double valorSaque = scanner.nextDouble();
            conta.sacar(valorSaque);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("Saldo restante: R$ " + conta.getSaldo());
        scanner.close();
    }
}