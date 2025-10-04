public abstract class Proceso {
    private final int pid;
    private final String nombre;
    private static int contadorPid = 1;

    public Proceso(String nombre) {
        this.pid = ++contadorPid;
        this.nombre = nombre;
    }

    public abstract String ejecutar();

    @Override
    public String toString() {
        return "PID: " + this.pid + " | Nombre: " + this.nombre + " | Tipo: " + this.getClass().getSimpleName();
    }

    public int getPid() {
        return pid;
    }

    public String getNombre() {
        return nombre;
    }
}