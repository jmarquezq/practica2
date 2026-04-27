package sportCenterSolutions;

import java.util.ArrayList;

public class Reservas {

    private int totalRegistradas;
    private int totalReservadas;
    private ArrayList<Cancha> listadoCanchas;
    private final int MAX_CANCHAS = 50;

    public Reservas() {
        this.listadoCanchas = new ArrayList<>();
        this.totalRegistradas = 0;
        this.totalReservadas = 0;
    }

    public void registrarCancha(Cancha cancha) {
        if (totalRegistradas < MAX_CANCHAS) {
            listadoCanchas.add(cancha);
            totalRegistradas++;
            System.out.println("Cancha registrada con éxito.");
        } else {
            System.out.println("Error: Se ha alcanzado el límite de 50 canchas.");
        }
    }

    public void confirmarReserva(String codigo) {
        for (Cancha c : listadoCanchas) {
            if (c.getCodigo().equalsIgnoreCase(codigo) && c.isDisponible()) {
                c.reservar();
                totalReservadas++;
                System.out.println("Reserva realizada correctamente.");
                return;
            }
        }
        System.out.println("La cancha no existe o ya está reservada.");
    }

    public void liberarEspacio(String codigo) {
        for (Cancha c : listadoCanchas) {
            if (c.getCodigo().equalsIgnoreCase(codigo) && !c.isDisponible()) {
                c.liberar();
                totalReservadas--;
                System.out.println("Cancha liberada.");
                return;
            }
        }
    }

    // Reporte usando Varargs y Boxing (Integer...)
    public void mostrarReporteControl(Integer... codigosFiltro) {
        System.out.println("\n--- REPORTE DE CONTROL ---");
        System.out.println("Total de canchas almacenadas: " + totalRegistradas);
        System.out.println("Canchas actualmente reservadas: " + totalReservadas);
    }

    public ArrayList<Cancha> getListadoCanchas() {
        return listadoCanchas;
    }
}
