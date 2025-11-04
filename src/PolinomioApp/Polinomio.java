package PolinomioApp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Polinomio {
    private ArrayList<Termino> terminos;

    public Polinomio() {
        terminos = new ArrayList<>();
    }

    public void agregarTermino(double coef, int exp) {
        terminos.add(new Termino(coef, exp));
    }

    public ArrayList<Termino> getTerminos() {
        return terminos;
    }

    // 🔹 Método que multiplica dos polinomios y devuelve un HashMap
    public static HashMap<Integer, Double> multiplicar(Polinomio a, Polinomio b) {
        HashMap<Integer, Double> resultado = new HashMap<>();

        for (Termino t1 : a.getTerminos()) {
            for (Termino t2 : b.getTerminos()) {
                int nuevoExp = t1.getExponente() + t2.getExponente();
                double nuevoCoef = t1.getCoeficiente() * t2.getCoeficiente();

                // Si ya existe ese exponente, se suma el coeficiente
                resultado.put(nuevoExp, resultado.getOrDefault(nuevoExp, 0.0) + nuevoCoef);
            }
        }

        return resultado;
    }

    // 🔹 Método auxiliar para mostrar el HashMap ordenado
    public static void mostrarResultado(HashMap<Integer, Double> mapa) {
        System.out.println("\n--- RESULTADO (HashMap) ---");
        mapa.entrySet().stream()
            .sorted((e1, e2) -> e2.getKey().compareTo(e1.getKey())) // ordenar por exponente descendente
            .forEach(e -> System.out.printf("Exponente: %d  →  Coeficiente: %.2f%n", e.getKey(), e.getValue()));
    }
}
