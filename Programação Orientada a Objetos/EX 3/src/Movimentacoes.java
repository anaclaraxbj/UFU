public class Movimentacoes {
        String tipo; // "Depósito", "Saque" ou "Transferência"
        double valor;

        public Movimentacoes(String tipo, double valor) {
            this.tipo = tipo;
            this.valor = valor;
        }
    }
//Melhore o programa que modele o conceito de conta corrente, banco e clientes.
//Uma conta corrente tem o cliente, o saldo e se é cliente especial ou não, emitir um saldo. Agora, o ideal seria destacar os dados do cliente: nome, endereço, saldo bancário.
//
//Em uma conta corrente, você pode depositar um valor, retirar um valor ou transferir um valor para outra conta corrente. Além disso, agora para cada conta é necessário emitir o extrato da conta. Para isto, é necessário "armazenar" todas as movimentações de depósito, retirada e transferência.
//
//Faça um main de teste que crie dois clientes cada um com sua conta corrente, e faça um depósito, uma retirada, e uma transferência entre estes clientes.
//
//Não é necessário fazer interação com o usuário, crie um main que faça a criação de todos os objetos
//
//Entregue um PDF com o código escrito e print da tela de execução.