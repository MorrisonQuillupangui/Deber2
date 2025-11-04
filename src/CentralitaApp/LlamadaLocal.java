package CentralitaApp;

public class LlamadaLocal extends Llamada {

    public LlamadaLocal(String numeroOrigen, String numeroDestino, int duracion) {
        super(numeroOrigen, numeroDestino, duracion);
        calcularCoste();
    }

    @Override
    public void calcularCoste() {
        coste = duracion * 0.05; // 5 centavos por segundo
    }

    @Override
    public String toString() {
        return "[Llamada Local] " + super.toString();
    }
}
