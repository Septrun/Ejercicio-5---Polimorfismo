import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Planificador planificador = new Planificador();

        cargarDemo(planificador);

        int opcion = -1;
        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        registrarNuevoProceso(scanner, planificador);
                        break;
                    case 2:
                        mostrarListaProcesos(planificador);
                        break;
                    case 3:
                        ejecutarProcesos(planificador);
                        break;
                    case 0:
                        System.out.println("\nSaliendo del simulador. Gracias por usarlo!");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente de nuevo, por favor.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Ingrese un número.");
                scanner.nextLine();
                opcion = -1;
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("Simulador de Procesos NVIDIA");
        System.out.println("1. Registrar un nuevo proceso");
        System.out.println("2. Mostrar lista de los procesos registrados");
        System.out.println("3. Ejecutar todos los procesos");
        System.out.println("0. Salir");
        System.out.print("Por favor, ingrese una opción: ");
    }

    private static void mostrarSubmenuRegistro() {
        System.out.println("\nTipos de Proceso");
        System.out.println("1. Proceso CPU");
        System.out.println("2. Proceso I/O");
        System.out.println("3. Daemon");
        System.out.println("4. Proceso de Red");
        System.out.print("Por favor, seleccione el tipo de proceso: ");
    }
 
    private static void mostrarListaProcesos(Planificador planificador) {
        System.out.println("\nLista de Procesos Registrados");
        List<Proceso> procesos = planificador.getListaProcesos();
        if (procesos.isEmpty()) {
            System.out.println("No hay procesos en la cola.");
            return;
        }

        for (Proceso p : procesos) {
            System.out.println(p);
        }
    }

    private static void ejecutarProcesos(Planificador planificador) {
        System.out.println("\nInicio de la ejecución.");
        List<String> resultados = planificador.ejecutarTodos();

        for (String resultado : resultados) {
            System.out.println(resultado);
        }
        
        System.out.println("Fin de la ejecución.");

        planificador.limpiarProcesos();
    }

    private static void cargarDemo(Planificador planificador) {
        planificador.registrarProceso(new ProcesoCPU("Compilador Java", 20));
        planificador.registrarProceso(new ProcesoIO("Lectura del disco", "SSD"));
        planificador.registrarProceso(new Daemon("Monitor Red", "Registro de Eventos"));
        planificador.registrarProceso(new ProcesoCPU("Renderizador 3D", 5));
        planificador.registrarProceso(new ProcesoRed("Renderizador 3D", "https://canvas.com", 5));
        System.out.println("Procesos de demo cargados.");
    }

    private static void registrarNuevoProceso(Scanner scanner, Planificador planificador) {
        mostrarSubmenuRegistro();
        try {
            int tipo = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Ingrese el nombre del nuevo proceso: ");
            String nombre = scanner.nextLine();
            
            Proceso nuevoProceso = null;

            switch (tipo) {
                case 1:
                    System.out.print("Ingrese los ciclos de CPU requeridos: ");
                    int ciclos = scanner.nextInt();
                    nuevoProceso = new ProcesoCPU(nombre, ciclos);
                    break;
                case 2:
                    System.out.print("Ingrese el nombre del dispositivo I/O: ");
                    String dispositivo = scanner.nextLine();
                    nuevoProceso = new ProcesoIO(nombre, dispositivo);
                    break;
                case 3:
                    System.out.print("Ingrese el servicio del Daemon: ");
                    String servicio = scanner.nextLine();
                    nuevoProceso = new Daemon(nombre, servicio);
                    break;
                case 4:
                    System.out.print("Ingrese la URL de destino: ");
                    String url = scanner.nextLine();
                    System.out.print("Ingrese el tamaño de datos a transferir (MB): ");
                    int tamano = scanner.nextInt();
                    nuevoProceso = new ProcesoRed(nombre, url, tamano);
                    break;
                default:
                    System.out.println("Tipo de proceso no reconocido.");
                    return;
            }

            if (nuevoProceso != null) {
                planificador.registrarProceso(nuevoProceso);
                System.out.println("Proceso " + nuevoProceso.getNombre() + " registrado exitosamente.");
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Entrada numérica inválida. Registro cancelado.");
            scanner.nextLine();
        }
    }
}