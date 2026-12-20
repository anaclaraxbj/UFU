import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        FabricaPersonagens fabrica = new FabricaPersonagens();
        ArenaRPG arena = new ArenaRPG(fabrica);

        String[] tipos = {"guerreiro", "mago", "arqueiro"};
        Personagem[] criados = new Personagem[tipos.length];

        // ===== Cenario 1: criacao via fabrica, AtaqueNormal, executarAtaques() =====
        System.out.println("===== Cenario 1: criacao dos personagens e ataques da arena =====");
        for (int i = 0; i < tipos.length; i++) {
            System.out.print("Nome do " + tipos[i] + ": ");
            String nome = entrada.nextLine();

            criados[i] = arena.adicionarPersonagem(tipos[i], nome);
            criados[i].setEstrategiaAtaque(new AtaqueNormal());
        }

        System.out.println();
        arena.executarAtaques();

        // ===== Cenario 2: troca de estrategia na mesma instancia =====
        System.out.println();
        System.out.println("===== Cenario 2: troca dinamica de estrategia do Guerreiro =====");
        Personagem guerreiro = criados[0];

        guerreiro.atacar();
        guerreiro.setEstrategiaAtaque(new AtaqueEspecial());
        guerreiro.atacar();

        // ===== Cenario 3: monstro legado adaptado =====
        System.out.println();
        System.out.println("===== Cenario 3: monstro legado (Adapter) =====");
        Personagem monstro = arena.adicionarPersonagem("monstro", "Monstro Sombrio");
        monstro.atacar();

        // ===== Extra: tipo desconhecido retorna null =====
        System.out.println();
        System.out.println("===== Extra: tipo desconhecido =====");
        Personagem desconhecido = arena.adicionarPersonagem("paladino", "Arthur");
        System.out.println("Retorno da fabrica: " + desconhecido);

        // ===== Lab: Personagens Sombrios =====
        System.out.println();
        System.out.println("===== Lab: Personagens Sombrios =====");
        FabricaSombria fabricaSombria = new FabricaSombria();
        ArenaRPG arenaSombria = new ArenaRPG(fabricaSombria);
        String[] tiposSombrios= {"guerreiro sombrio", "mago sombrio", "arqueiro sombrio"};
        Personagem[] criadosSombrios= new Personagem[tiposSombrios.length];

        for(int i=0; i< tiposSombrios.length; i++){
            System.out.print("Nome do " + tiposSombrios[i] + ": ");
            String nomeS = entrada.nextLine();

            criadosSombrios[i] = arenaSombria.adicionarPersonagem(tiposSombrios[i], nomeS);
            criadosSombrios[i].setEstrategiaAtaque(new AtaqueEspecial());
        }

        //CENÁRIO 4
        System.out.println();
        arenaSombria.executarAtaques();

        entrada.close();
    }
}
