public class DescontoFuncionario implements EstrategiaDesconto{
    private final static double desconto = 0.70;

    @Override
    public double calcular(double preco) {
        return preco - (preco * desconto);
    }
}
