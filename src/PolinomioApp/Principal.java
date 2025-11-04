package PolinomioApp;

import java.util.HashMap;

public class Principal {
    public static void main(String[] args) {

        // Polinomio A: 4x^50 - 8x^100 + 2
        Polinomio A = new Polinomio();
        A.agregarTermino(4, 50);
        A.agregarTermino(-8, 100);
        A.agregarTermino(2, 0);

        // Polinomio B: 6x^100 + 4
        Polinomio B = new Polinomio();
        B.agregarTermino(6, 100);
        B.agregarTermino(4, 0);

        // Multiplicación
        HashMap<Integer, Double> resultado = Polinomio.multiplicar(A, B);

        // Mostrar
        Polinomio.mostrarResultado(resultado);
    }
}
