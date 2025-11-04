package CentralitaApp;

import java.util.ArrayList;

public class Centralita {
    private ArrayList<Llamada> llamadas;
    private double costeTotal;

    public Centralita() {
        llamadas = new ArrayList<>();
        costeTotal = 0;
    }

    public void registrarLlamada(Llamada llamada) {
        llamadas.add(llamada);
        costeTotal += llamada.getCoste();
        System.out.println("Llamada registrada: " + llamada);
    }

    public void mostrarResumen() {
        System.out.println("\n=== RESUMEN DE LLAMADAS ===");
        for (Llamada l : llamadas) {
            System.out.println(l);
        }
        System.out.println("Total de llamadas: " + llamadas.size());
        System.out.println("Costo total: $" + String.format("%.2f", costeTotal));
    }
}
