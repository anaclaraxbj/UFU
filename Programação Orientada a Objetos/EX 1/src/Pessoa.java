public class Pessoa {
    String nome;
    double peso, altura;

    double calculaIMC() {
        return peso / (altura * altura);
    }

    String avaliaIMC() {
        double IMC = calculaIMC();

        if (IMC < 18.5) {
            return "abaixo do peso!!!";
        }
        if (IMC >= 18.5 && IMC <= 25) {
            return "com peso normal.";
        }
        if (IMC > 25 && IMC <= 30) {
            return "acima do peso.";
        }

        return "obeso!!!";
    }
}