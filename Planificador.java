import java.util.ArrayList;
import java.util.List;

public class Planificador {
    private final List<Proceso> listaProcesos;

    public Planificador() {
        this.listaProcesos = new ArrayList<>();
    }

    public void registrarProceso(Proceso proceso) {
        listaProcesos.add(proceso);
    }

    public List<String> ejecutarTodos() {
        List<String> resultados = new ArrayList<>();
        for (Proceso p : listaProcesos) {
            resultados.add(p.toString() + " -> " + p.ejecutar());
        }
        return resultados;
    }

    public List<Proceso> getListaProcesos() {
        return listaProcesos;
    }

    public void limpiarProcesos() {
        listaProcesos.clear();
    }
}