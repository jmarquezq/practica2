package sportCenterSolutions;

import java.util.Scanner;

public class Main {
	private static Reservas sistema = new Reservas();
    private static Scanner leer = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0; 
        do {
            System.out.println("\n--- SPORTCENTER SOLUTIONS ---");
            System.out.println("1. Registrar Cancha");
            System.out.println("2. Listado General");
            System.out.println("3. Realizar Reserva");
            System.out.println("4. Liberar Cancha");
            System.out.println("5. Reporte de Control");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            
            if(leer.hasNextInt()) {
                opcion = leer.nextInt();
                gestionarOpcion(opcion);
            } else {
                System.out.println("Por favor, ingrese un número válido.");
                leer.next(); 
            }
        } while (opcion != 6);
    }

    private static void gestionarOpcion(int op) {
        switch (op) {
            case 1 -> metodoRegistrar();
            case 2 -> metodoConsultar();
            case 3 -> metodoReservar();
            case 4 -> metodoLiberar();
            case 5 -> sistema.mostrarReporteControl();
            case 6 -> System.out.println("Saliendo del sistema...");
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void metodoRegistrar() {
        System.out.print("Ingrese código único: "); String cod = leer.next();
        System.out.print("Tipo de cancha: "); String tipo = leer.next();
        System.out.print("Ubicación: "); String ubi = leer.next();
        System.out.print("Costo por hora: "); Double costo = leer.nextDouble();
        sistema.registrarCancha(new Cancha(cod, tipo, ubi, costo));
    }

    private static void metodoConsultar() {
        if (sistema.getListadoCanchas().isEmpty()) {
            System.out.println("No hay canchas registradas.");
        } else {
            for (Cancha c : sistema.getListadoCanchas()) {
                System.out.println(c);
            }
        }
    }

    private static void metodoReservar() {
        System.out.print("Código de cancha a reservar: ");
        sistema.confirmarReserva(leer.next());
    }

    private static void metodoLiberar() {
        System.out.print("Código de cancha a liberar: ");
        sistema.liberarEspacio(leer.next());
    }
}
