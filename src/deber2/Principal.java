
package deber2;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el año inicial: ");
        int anioInicio = sc.nextInt();

        System.out.print("Ingrese el año final: ");
        int anioFinal = sc.nextInt();

        // 👉 Aquí solo llamamos métodos, no hay lógica
        ArrayList<ArrayList<Mes>> calendario = CalendarioApp.crearCalendario(anioInicio, anioFinal);

        System.out.println("\n--- CALENDARIO COMPLETO ---");
        CalendarioApp.imprimirCalendarioCompleto(calendario, anioInicio);

        System.out.print("\nIngrese un año específico: ");
        int anioEspecifico = sc.nextInt();

        CalendarioApp.imprimirCalendarioPorAnio(calendario, anioInicio, anioEspecifico);
    }
}
