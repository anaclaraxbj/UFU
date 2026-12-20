import javax.swing.*;

public class Main {
    public static void main(String args[]) {
        // Dados da primeira pessoa
        Pessoa p = new Pessoa();

        p.nome = JOptionPane.showInputDialog("Entre com o nome da pessoa 1");
        p.altura = Double.parseDouble(JOptionPane.showInputDialog("Entre com a altura da pessoa 1"));
        p.peso = Double.parseDouble(JOptionPane.showInputDialog("Entre com o peso da pessoa 1"));

        JOptionPane.showMessageDialog(null,  "IMC da " + p.nome + "= "+ p.calculaIMC());
        JOptionPane.showMessageDialog(null, "Isto significa que a primeira pessoa esta " + p.avaliaIMC());

        // Dados da segunda pessoa
        Pessoa p2 = new Pessoa();

        p2.nome = JOptionPane.showInputDialog("Entre com o nome da pessoa 2");
        p2.altura = Double.parseDouble(JOptionPane.showInputDialog("Entre com a altura da pessoa 2"));
        p2.peso = Double.parseDouble(JOptionPane.showInputDialog("Entre com o peso da pessoa 2"));

        JOptionPane.showMessageDialog(null, "IMC da " + p2.nome + "= "+  p2.calculaIMC());
        JOptionPane.showMessageDialog(null, "Isto significa que a segunda pessoa esta " + p2.avaliaIMC());
    }
}