public class MainTarefa10 {
    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("  PARTE 2: TESTE DA PILHA SEM GENERICS");
        System.out.println("=============================================");

        PilhaSemGenerics pilhaMista = new PilhaSemGenerics();

        pilhaMista.push("Texto de Teste");
        pilhaMista.push(100);

        System.out.println("-> Inseridos: Uma String e um Integer na mesma pilha.");

        try {
            System.out.println("-> Tentando dar pop() e converter (cast) para String...");

            Object elementoTopo = pilhaMista.pop();
            String texto = (String) elementoTopo;

            System.out.println("Isso não vai imprimir: " + texto);
        } catch (ClassCastException e) {
            System.out.println("[ERRO CAPTURADO EM TEMPO DE EXECUÇÃO]");
            System.out.println("ClassCastException: Não é possível converter um Integer para String!");
            System.out.println("Esse é o perigo de não usar Generics: O compilador não avisa o erro.");
        }

        System.out.println("\n=============================================");
        System.out.println("  PARTE 4: TESTE DA PILHA COM GENERICS");
        System.out.println("=============================================");

        PilhaGenerica<String> pilhaString = new PilhaGenerica<>();

        pilhaString.push("Primeira Palavra");
        pilhaString.push("Segunda Palavra");
        System.out.println("-> Inseridos 2 itens do tipo String com sucesso.");

        System.out.println("\n-> A tentativa de inserir um número: 'pilhaString.push(123);'");
        System.out.println("-> Se descomentada, gera ERRO DE COMPILAÇÃO imediato (vermelho na IDE).");
        System.out.println("-> Motivo: O Java agora sabe que a pilha SÓ aceita String.");

        String topoSeguro = pilhaString.pop();
        System.out.println("\nRetirado com segurança e sem precisar de Cast: " + topoSeguro);
    }
}