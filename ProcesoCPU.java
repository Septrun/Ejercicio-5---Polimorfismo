public class ProcesoCPU extends Proceso {
    private final int ciclosRequeridos;

    public ProcesoCPU(String nombre, int ciclosRequeridos) {
        super(nombre);
        this.ciclosRequeridos = ciclosRequeridos;
    }

    @Override
    public String ejecutar() {
        return "Ejecutando cálculo. " + "Se requiere " + ciclosRequeridos + " ciclos. " + "Resultado: Tarea de compilación finalizada.";
    }

    public String ejecutar(int prioridad) {
        return "Ejecutando cálculo con prioridad " + prioridad + ". " + "Ciclos requeridos: " + ciclosRequeridos + ".";
    }
}