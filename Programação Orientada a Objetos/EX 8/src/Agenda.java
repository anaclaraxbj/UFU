import java.util.*;
class Agenda {
  private ArrayList<Contato> agenda = new ArrayList<>();

    public void novoContato (Contato c){
        agenda.add(c);
    }

    public Contato buscarContato (String a){
        for (Contato c : agenda){
            if(c.getNome().equals(a)){
              return c;
            }
        }
        return null;
    }

    public void apagaContato (Contato c){
        agenda.remove(c);
    }
}