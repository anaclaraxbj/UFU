import java.util.*;
public class TesteLab {
    public static void main(String[] args) {
        Robo[] robos = {
                new RoboExplorador(),
                new RoboSeguranca(),
                new RoboEntrega(),
                new RoboMedico(),
                new RoboBombeiro(),
        };

        System.out.println("Percorrendo o vetor de robos: ");

        for (Robo robo: robos){
            System.out.println("Robo: " + robo.getClass().getSimpleName());
            robo.mover();
            robo.comunicar();
            robo.executarAcao();
            System.out.println();
        }

        System.out.println("Trocando o comportamento de um robô dinamicamente: ");

        Robo roboescolhido= robos[3];
        System.out.println("Robo escolhido: " + roboescolhido.getClass().getSimpleName() + ". Agora ele voará.");
        roboescolhido.setLocomocao(new Voar());
        roboescolhido.mover();
        roboescolhido.comunicar();
        roboescolhido.executarAcao();

        System.out.println("\nParte A- Questão 1 (TRABALHO 6)");
        Robo objetoEntrega = new RoboEntrega();
        objetoEntrega.mover();
        objetoEntrega.setLocomocao(new Voar());
        objetoEntrega.mover();
    }
}