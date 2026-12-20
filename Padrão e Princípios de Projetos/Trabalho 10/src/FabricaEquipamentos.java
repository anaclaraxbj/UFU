public class FabricaEquipamentos{
    public static EquipamentoDecorator criarEquipamentos(String tipo, Personagem personagem){
        switch (tipo) {
            case "espada":
                return new Espada(personagem);
            case "escudo":
                return new Escudo(personagem);
            case "anelmagico":
                return new AnelMagico(personagem);
                default:
                throw new IllegalArgumentException("Nao foi possivel criar o equipamento!");
        }
    }
}
