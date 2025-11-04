package CentralitaApp;

public class LlamadaProvincial extends Llamada {

    private int franja; // 1, 2 o 3

    public LlamadaProvincial(String numeroOrigen, String numeroDestino, int duracion, int franja) {
        super(numeroOrigen, numeroDestino, duracion);
        this.franja = franja;
        calcularCoste();
    }

    @Override
    public void calcularCoste() {
        double tarifa = switch (franja) {
            case 1 -> 0.08;
            case 2 -> 0.12;
            case 3 -> 0.16;
            default -> 0.0;
        };
        coste = duracion * tarifa;
    }

    @Override
    public String toString() {
        return "[Llamada Provincial - Franja " + franja + "] " + super.toString();
    }
}
