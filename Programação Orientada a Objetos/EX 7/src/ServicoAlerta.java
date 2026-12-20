public class ServicoAlerta {
    private final Notificador notificador; // Atributo polimórfico (Interface)

    // O construtor recebe qualquer classe que seja um subtipo de Notificador
    public ServicoAlerta(Notificador notificador) {
        this.notificador = notificador;
    }

    public void alertaCritico(String mensagem) {
        // Aplica o prefixo obrigatório e delega o envio para o notificador atual
        this.notificador.enviar("Alerta Crítico: " + mensagem);
    }
}