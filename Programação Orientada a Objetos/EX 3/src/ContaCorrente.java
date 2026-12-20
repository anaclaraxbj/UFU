import java.awt.event.MouseMotionAdapter;
import java.util.ArrayList;
import java.util.List;

public class ContaCorrente {
    Cliente pessoa;
    double saldo;
    boolean clienteespecial;
    List<Movimentacoes> extrato= new ArrayList<>();

    public void deposita(double valor){
        this.saldo+= valor;
        extrato.add(new Movimentacoes("Deposito", valor));
    }

    public void saque(double valor){
        if(clienteespecial == true || this.saldo >= valor){
            this.saldo-= valor;
            extrato.add(new Movimentacoes("Saque", valor));
        }

    }
    public void transferir(double valor, ContaCorrente destino){
        if( clienteespecial == true || this.saldo >= valor){
            this.saque(valor);
            destino.deposita(valor);
            extrato.add(new Movimentacoes("Transferencia", valor));
        }
    }
    public void imprimir(){
        System.out.println(" Extrato da conta de: " + pessoa.nome);
        for (Movimentacoes mov : extrato) {
            System.out.println("Operação: " + mov.tipo + " | Valor: R$ " + mov.valor);
        }
        System.out.println("Saldo Atual: R$ " + this.saldo);
        System.out.println("-----------------------------");
    }
}

