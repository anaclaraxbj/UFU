public class TesteLab {
    public static void main(String[] args) {
        Robo[] robos = {
                new RoboExplorador(),
                new RoboSeguranca(),
                new RoboEntrega(),
                new RoboMedico(),
                new RoboBombeiro(),
        };

        for(Robo robo: robos){
             System.out.println("ROBO= " + robo.getClass().getSimpleName());
             robo.executarMissao();
            System.out.println();
         }
    }
}