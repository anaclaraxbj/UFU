class Contato {
    private String nome;
    private int telefone;
    private String endereco;

    public Contato(String a, int t, String e){
        this.nome = a;
        this.endereco = e;
        this.telefone = t;
    }

    public int getTelefone() {return telefone;}
    public String getEndereco() {return endereco;}
    public String getNome() {return nome;}

}