public class DescontoNormal implements EstrategiaDesconto {
    private static final double PERCENTUAL = 0.02; // 2%

    @Override
    public double calcular(double preco) {
        return preco - (preco * PERCENTUAL);
    }
}
