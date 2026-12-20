public class DescontoPromocional implements EstrategiaDesconto {
    private static final double PERCENTUAL = 0.15; // 15%

    @Override
    public double calcular(double preco) {
        return preco - (preco * PERCENTUAL);
    }
}
