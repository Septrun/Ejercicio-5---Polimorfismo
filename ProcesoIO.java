public class ProcesoIO extends Proceso {
    private final String dispositivo;

    public ProcesoIO(String nombre, String dispositivo) {
        super(nombre);
        this.dispositivo = dispositivo;
    }

    @Override
    public String ejecutar() {
        return "Solicitando el tiempo de espera al dispositivo '" + dispositivo + "'. " + "Esperando respuesta.";
    }
}