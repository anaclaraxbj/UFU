public class PersonagemEquipavel{
    private Personagem personagem;
        private EquipamentoDecorator equipamento;

        public PersonagemEquipavel(Personagem p, EquipamentoDecorator e) {
            this.personagem = p;
            this.equipamento = e;
    }

    public Personagem getPersonagem() {
        return personagem;
    }
    public void equipar(String tipo) {
            personagem = FabricaEquipamentos.criarEquipamentos(tipo, personagem);
    }

}
