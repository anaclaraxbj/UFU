public class ContaCorrente {
    String cliente;
    double saldo;
    boolean clienteespecial;

    public void deposita(double n){
        this.saldo+= n;
    }

    public void saque(double x){
        if(clienteespecial == true || this.saldo >= x){
            this.saldo-= x;
        }

    }
    public void transferir(double a, ContaCorrente destino){
        if( clienteespecial == true || this.saldo >= a){
            this.saque(a);
            destino.deposita(a);
        }
    }
    public void retornarvalor(){
        System.out.println("O saldo do(a) " + this.cliente + " eh= " + this.saldo);
    }
}
