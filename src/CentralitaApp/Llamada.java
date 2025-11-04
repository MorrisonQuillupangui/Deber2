package CentralitaApp;

public class Llamada {
    protected String numeroOrigen;
    protected String numeroDestino;
    protected int duracion; // en segundos
    protected double coste;

    public Llamada(String numeroOrigen, String numeroDestino, int duracion) {
        this.numeroOrigen = numeroOrigen;
        this.numeroDestino = numeroDestino;
        this.duracion = duracion;
        this.coste = 0;
    }

    public double getCoste() {
        return coste;
    }

    public void calcularCoste() {
        // Se sobreescribe en las subclases
    }

    @Override
    public String toString() {
        return "Origen: " + numeroOrigen + ", Destino: " + numeroDestino +
               ", Duración: " + duracion + "s, Costo: $" + String.format("%.2f", coste);
    }
}
