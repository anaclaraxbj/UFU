import java.util.ArrayList;
import java.util.List;

public class LeFigaroDigital implements JornalDigital {
    private List<AssinanteApp> assinantes = new ArrayList<>();
    private String noticia;

    @Override
    public void inscrever(AssinanteApp assinante) {
        assinantes.add(assinante);
    }

    @Override
    public void cancelar(AssinanteApp assinante) {
        assinantes.remove(assinante);
    }

    @Override
    public void notificar() {
        for (AssinanteApp assinante : assinantes) {
            assinante.atualizar();
        }
    }
    public void novaNoticia(String noticia) {
        this.noticia = noticia;
        notificar();
    }
    public String getNoticia(){
        return noticia;
    }
}
