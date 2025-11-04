
package deber2;



import java.util.ArrayList;

public class CalendarioApp {

    public static ArrayList<ArrayList<Mes>> crearCalendario(int anioInicio, int anioFinal) {
        ArrayList<ArrayList<Mes>> anios = new ArrayList<>();

        for (int anio = anioInicio; anio <= anioFinal; anio++) {
            ArrayList<Mes> meses = new ArrayList<>();
            for (int m = 1; m <= 12; m++) {
                meses.add(new Mes(m, anio));
            }
            anios.add(meses);
        }

        return anios;
    }

    public static void imprimirCalendarioCompleto(ArrayList<ArrayList<Mes>> calendario, int anioInicio) {
        int anio = anioInicio;
        for (ArrayList<Mes> listaMeses : calendario) {
            System.out.println("\nAno: " + anio);
            for (Mes mes : listaMeses) {
                System.out.println("  " + mes);
            }
            anio++;
        }
    }

    // Sobrecarga: solo muestra un año específico
    public static void imprimirCalendarioPorAnio(ArrayList<ArrayList<Mes>> calendario, int anioInicio, int anioBuscado) {
        int index = anioBuscado - anioInicio;
        if (index < 0 || index >= calendario.size()) {
            System.out.println("Año no encontrado.");
            return;
        }

        ArrayList<Mes> meses = calendario.get(index);
        System.out.println("\n--- AÑO " + anioBuscado + " ---");
        for (Mes m : meses) {
            System.out.println("Mes " + m.getNumero() + ":");
            for (Dia d : m.getDias()) {
                System.out.println("  " + d);
            }
        }
    }
}
