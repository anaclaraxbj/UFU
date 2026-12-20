import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] tipos = {"guerreiro", "mago", "arqueiro"};

// Cenário 1
        System.out.println("Cenário 1:");
        ArenaRPG arena = new ArenaClassica();          // tipo declarado: ArenaRPG
        Personagem[] classicos = new Personagem[tipos.length];
        for (int i = 0; i < tipos.length; i++) {
            System.out.print("Nome do " + tipos[i] + ": ");
            classicos[i] = arena.adicionarPersonagem(tipos[i], entrada.nextLine());
            classicos[i].setEstrategiaAtaque(new AtaqueNormal());
        }
        arena.executarAtaques();
        System.out.println();

// Cenário 2: mesmo Guerreiro, estratégia nova
        System.out.println("Cenário 2:");
        classicos[0].setEstrategiaAtaque(new AtaqueEspecial());
        classicos[0].atacar();
        System.out.println();

// Cenário 3: monstro (Adapter) na arena clássica
        System.out.println("Cenário 3:");
        Personagem monstroClassico = arena.adicionarPersonagem("monstro", "Monstro Sombrio");
        monstroClassico.atacar();
        System.out.println();

// Cenário 4: a MESMA variável passa a apontar para outra arena
        System.out.println("Cenário 4:");
        arena = new ArenaSombria();
        String[] tiposSombria = {"guerreiro", "mago", "arqueiro", "monstro"};
        Personagem[] sombrios = new Personagem[tiposSombria.length];
        for (int i = 0; i < tiposSombria.length; i++) {
            System.out.print("Nome do " + tiposSombria[i] + " (sombria): ");
            sombrios[i] = arena.adicionarPersonagem(tiposSombria[i], entrada.nextLine());
            sombrios[i].setEstrategiaAtaque(new AtaqueNormal());
        }
        arena.executarAtaques();
        try {
            arena.adicionarPersonagem("paladino", "Arthur");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        System.out.println();

    // Lab 3: MAGO E BARBÁRO
        System.out.println("LABORATORIO:");
        ArenaClassica arenaClassica = new ArenaClassica();
        Personagem personagemC = arenaClassica.adicionarPersonagem("mago", "ANA");
        personagemC.setEstrategiaAtaque(new AtaqueNormal());
        arenaClassica.iniciarCombate();

        ArenaSombria arenaSombria = new ArenaSombria();
        Personagem personagemS = arenaSombria.adicionarPersonagem("arqueiro", "CLARA");
        personagemS.setEstrategiaAtaque(new AtaqueEspecial());
        arenaSombria.iniciarCombate();
        System.out.println();
    }
}
