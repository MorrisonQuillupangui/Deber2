package CentralitaApp;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Centralita central = new Centralita();

        int opcion;
        do {
            System.out.println("\n--- CENTRALITA TELEFONICA ---");
            System.out.println("1. Registrar llamada local");
            System.out.println("2. Registrar llamada provincial");
            System.out.println("3. Mostrar resumen de llamadas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> registrarLlamadaLocal(sc, central);
                case 2 -> registrarLlamadaProvincial(sc, central);
                case 3 -> central.mostrarResumen();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion no valida");
            }
        } while (opcion != 0);
    }

    // 🔹 Métodos separados (fuera del main)
    public static void registrarLlamadaLocal(Scanner sc, Centralita central) {
        System.out.print("Numero origen: ");
        String origen = sc.next();
        System.out.print("Numero destino: ");
        String destino = sc.next();
        System.out.print("Duracion (segundos): ");
        int duracion = sc.nextInt();

        Llamada local = new LlamadaLocal(origen, destino, duracion);
        central.registrarLlamada(local);
    }

    public static void registrarLlamadaProvincial(Scanner sc, Centralita central) {
        System.out.print("Numero origen: ");
        String origen = sc.next();
        System.out.print("Numero destino: ");
        String destino = sc.next();
        System.out.print("Duracion (segundos): ");
        int duracion = sc.nextInt();
        System.out.print("Franja horaria (1, 2, 3): ");
        int franja = sc.nextInt();

        Llamada provincial = new LlamadaProvincial(origen, destino, duracion, franja);
        central.registrarLlamada(provincial);
    }
}
