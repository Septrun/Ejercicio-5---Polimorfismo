public class ProcesoRed extends Proceso {
    private final String urlDestino;
    private final int tamanoDatosMB;

    public ProcesoRed(String nombre, String urlDestino, int tamanoDatosMB) {
        super(nombre);
        this.urlDestino = urlDestino;
        this.tamanoDatosMB = tamanoDatosMB;
    }

    @Override
    public String ejecutar() {
        return "Iniciando la transferencia de red. Ahora está conectando a: " + urlDestino +
               ". El tamaño de la descarga es: " + tamanoDatosMB + "MB. Esperando ACK (Acknowledge).";
    }

    public String ejecutar(String protocolo) {
        return this.ejecutar() + " (Protocolo usado: " + protocolo + ")";
    }
}