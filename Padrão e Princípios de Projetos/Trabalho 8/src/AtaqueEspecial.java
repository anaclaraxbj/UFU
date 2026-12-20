public class AtaqueEspecial implements EstrategiaAtaque {
    @Override
    public void atacar(String nome) {
        System.out.println(nome + " realiza um ATAQUE ESPECIAL devastador!");
    }
}
