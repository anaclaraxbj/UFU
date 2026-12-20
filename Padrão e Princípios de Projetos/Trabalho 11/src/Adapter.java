interface LeitorDados {
void carregar(String arquivo);
void exibir();
}
class LeitorJson implements LeitorDados {
    private String arquivo;
    public void carregar(String arquivo) {
        this.arquivo = arquivo;
    }
    public void exibir() {
        System.out.println("Exibindo JSON: " + arquivo);
    }
}
class ComponenteXmlLegado {
    private String caminho;
    public void definirArquivoXml(String caminho) {
        this.caminho = caminho;
    }
    public void prepararXml() {
        System.out.println("Preparando XML");
    }
    public void mostrarXml() {
        System.out.println("Exibindo XML: " + caminho);
    }
}
class LeitorXmlAdapter implements LeitorDados {
    private ComponenteXmlLegado componente;
    public LeitorXmlAdapter (){
        this.componente = new ComponenteXmlLegado();
    }
    public void carregar(String arquivo){
        this.componente.definirArquivoXml(arquivo);
    }
    public void exibir() {
        this.componente.prepararXml();
        this.componente.mostrarXml();
    }

}
public class Adapter {
}
