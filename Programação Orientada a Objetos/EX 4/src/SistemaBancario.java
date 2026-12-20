import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco("Banco Central do Java");

        // 1. Requisito: Criar banco com dois clientes, contas diferentes
        Cliente cliente1 = new Cliente("João da Silva", "Rua das Flores, 123");
        ContaCorrente conta1 = new ContaCorrente(1001, cliente1, 500.0, false);

        Cliente cliente2 = new Cliente("Maria Oliveira", "Avenida Brasil, 456");
        ContaCorrente conta2 = new ContaCorrente(1002, cliente2, 1000.0, true);

        banco.adicionarConta(conta1);
        banco.adicionarConta(conta2);

        // 2. Requisito: Fazer depósito, retirada e transferência via código antes do menu
        System.out.println(">>> Executando operações automáticas de teste...");
        conta1.depositar(200.0);          // João ganha 200
        conta2.retirar(150.0);            // Maria saca 150
        conta2.transferir(300.0, conta1); // Maria transfere 300 para João
        System.out.println(">>> Testes automáticos concluídos com sucesso!\n");

        // 3. Requisito: Interface com o usuário via Scanner
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n===== " + banco.getNome().toUpperCase() + " =====");
            System.out.println("1 - Emitir Saldo");
            System.out.println("2 - Emitir Extrato");
            System.out.println("3 - Realizar Depósito");
            System.out.println("4 - Realizar Saque");
            System.out.println("5 - Realizar Transferência");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 5) {
                System.out.print("Digite o número da sua conta: ");
                int numConta = scanner.nextInt();
                ContaCorrente contaAtual = banco.buscarConta(numConta);

                if (contaAtual == null) {
                    System.out.println("Erro: Conta não encontrada!");
                    continue;
                }

                switch (opcao) {
                    case 1:
                        contaAtual.emitirSaldo();
                        break;
                    case 2:
                        contaAtual.emitirExtrato();
                        break;
                    case 3:
                        System.out.print("Digite o valor do depósito: R$ ");
                        double valorDep = scanner.nextDouble();
                        if(contaAtual.depositar(valorDep)) {
                            System.out.println("Depósito realizado com sucesso!");
                        } else {
                            System.out.println("Valor inválido.");
                        }
                        break;
                    case 4:
                        System.out.print("Digite o valor do saque: R$ ");
                        double valorSaque = scanner.nextDouble();
                        if(contaAtual.retirar(valorSaque)) {
                            System.out.println("Saque realizado com sucesso!");
                        } else {
                            System.out.println("Saldo insuficiente ou valor inválido.");
                        }
                        break;
                    case 5:
                        System.out.print("Digite o número da conta destino: ");
                        int numDestino = scanner.nextInt();
                        ContaCorrente contaDestino = banco.buscarConta(numDestino);

                        if (contaDestino == null) {
                            System.out.println("Erro: Conta destino não encontrada!");
                        } else {
                            System.out.print("Digite o valor da transferência: R$ ");
                            double valorTransf = scanner.nextDouble();
                            if(contaAtual.transferir(valorTransf, contaDestino)) {
                                System.out.println("Transferência realizada com sucesso!");
                            } else {
                                System.out.println("Saldo insuficiente ou valor inválido.");
                            }
                        }
                        break;
                }
            } else if (opcao == 6) {
                System.out.println("Saindo do sistema... Obrigado por usar o " + banco.getNome() + "!");
            } else {
                System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}