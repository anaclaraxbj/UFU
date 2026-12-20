public class Main {
    public static void main(String[] args) {

        System.out.println("--- GUERREIRO ARTHUS LAB 10---");
        Personagem p = new Guerreiro("Arthus");
        p.getDescricao();
        System.out.println("Seu ataque= " + p.getAtaque());
        System.out.println("Seu defesa= " + p.getDefesa());
        System.out.println(" ");
        p = new Espada(p);
        p.getDescricao();
        System.out.println("Seu ataque= " + p.getAtaque());
        System.out.println("Seu defesa= " + p.getDefesa());
        System.out.println(" ");
        p = new Escudo(p);
        p.getDescricao();
        System.out.println("Seu ataque= " + p.getAtaque());
        System.out.println("Seu defesa= " + p.getDefesa());
        System.out.println(" ");
        p = new AnelMagico(p);
        p.getDescricao();
        System.out.println("Seu ataque= " + p.getAtaque());
        System.out.println("Seu defesa= " + p.getDefesa());
        System.out.println(" ");

        System.out.println("--- MAGO MERLIN LAB 10---");
        Personagem m = new Mago("Merlin");
        m.getDescricao();
        System.out.println("Seu ataque= " + m.getAtaque());
        System.out.println("Seu defesa= " + m.getDefesa());
        System.out.println(" ");
        m = new AnelMagico(m);
        m.getDescricao();
        m = new AnelMagico(m);
        m.getDescricao();
        System.out.println("Seu ataque= " + m.getAtaque());
        System.out.println("Seu defesa= " + m.getDefesa());
        System.out.println(" ");

        System.out.println("--- REVISÃO PARA A PROVA 2---");

        System.out.println("CRIAR O PERSONAGEM: Factory Method -");
        CriadorPersonagem criadorPersonagem =  new ArenaClassica();
        Personagem arqueiro = criadorPersonagem.criarPersonagem("arqueiro", "Lovelace");
        CriadorPersonagem criadorSombrio = new ArenaSombria();
        Personagem arqueirosombrio = criadorSombrio.criarPersonagem("arqueirosombrio", "Louis");

        System.out.println(arqueirosombrio.getDescricao());
        System.out.println(arqueiro.getDescricao());
        System.out.println("");

        System.out.println("CRIAR O EQUIPAMENTO: Simple Factory -");
        EquipamentoDecorator espada = FabricaEquipamentos.criarEquipamentos("espada", arqueiro);
        arqueiro.getDescricao();
        System.out.println("Seu ataque= " + espada.getAtaque());
        System.out.println("Seu defesa= " + espada.getDefesa());
        System.out.println(" ");

        System.out.println("APLICAR/ REMOVER OS EQUIPAMENTOS: Command -");

    }
}