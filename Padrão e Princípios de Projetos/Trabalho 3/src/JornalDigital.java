public interface JornalDigital {
    void inscrever(AssinanteApp assinante);
    void cancelar(AssinanteApp assinante);
    void notificar();
    String getNoticia();
}
