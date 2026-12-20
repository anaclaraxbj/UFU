import java.util.ArrayList;
import java.util.List;

class ContaCorrente {
    private int numero;
    private Cliente cliente;
    private double saldo;
    private boolean especial;
    private List<Movimentacao> extrato;

    public ContaCorrente(int numero, Cliente cliente, double saldoInicial, boolean especial) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldoInicial;
        this.especial = especial;
        this.extrato = new ArrayList<>();
        if (saldoInicial > 0) {
            extrato.add(new Movimentacao("Depósito Inicial", saldoInicial, "C"));
        }
    }

    public int getNumero() { return numero; }

    public boolean depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            extrato.add(new Movimentacao("Depósito", valor, "C"));
            return true;
        }
        return false;
    }

    public boolean retirar(double valor) {
        // Se for especial, permite saldo negativo. Se não for, bloqueia se não tiver saldo.
        if (valor > 0 && (especial || saldo >= valor)) {
            saldo -= valor;
            extrato.add(new Movimentacao("Saque", valor, "D"));
            return true;
        }
        return false;
    }

    public boolean transferir(double valor, ContaCorrente destino) {
        if (valor > 0 && (especial || saldo >= valor)) {
            this.saldo -= valor;
            this.extrato.add(new Movimentacao("Transferência enviada (Conta " + destino.getNumero() + ")", valor, "D"));

            destino.saldo += valor;
            destino.extrato.add(new Movimentacao("Transferência recebida (Conta " + this.numero + ")", valor, "C"));
            return true;
        }
        return false;
    }

    public void emitirSaldo() {
        System.out.println("\n--- DADOS DA CONTA ---");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Endereço: " + cliente.getEndereco());
        System.out.println("Conta: " + numero + (especial ? " [CLIENTE ESPECIAL]" : " [CLIENTE NORMAL]"));
        System.out.printf("SALDO ATUAL: R$ %.2f\n", saldo);
        System.out.println("----------------------");
    }

    public void emitirExtrato() {
        System.out.println("\n=== EXTRATO BANCÁRIO | CONTA " + numero + " ===");
        for (Movimentacao mov : extrato) {
            System.out.println(mov.toString());
        }
        System.out.println("---------------------------------");
        System.out.printf("SALDO FINAL: R$ %.2f\n", saldo);
        System.out.println("=================================");
    }
}
