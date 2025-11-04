package PolinomioApp;

public class Termino {
    private int exponente;
    private double coeficiente;

    public Termino(double coeficiente, int exponente) {
        this.coeficiente = coeficiente;
        this.exponente = exponente;
    }

    public int getExponente() {
        return exponente;
    }

    public double getCoeficiente() {
        return coeficiente;
    }

    @Override
    public String toString() {
        return coeficiente + "x^" + exponente;
    }
}
