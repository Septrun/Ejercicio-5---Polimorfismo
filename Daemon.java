public class Daemon extends Proceso {
    private final String servicio;

    public Daemon(String nombre, String servicio) {
        super(nombre);
        this.servicio = servicio;
    }

    @Override
    public String ejecutar() {
        return "Proceso de fondo Daemon activo. Brindando servicio: " + servicio + ". " + "La ejecución es continua.";
    }
}