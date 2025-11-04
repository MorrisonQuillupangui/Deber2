package deber2;

import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Calendar;

public class Mes {
    private int numero;
    private ArrayList<Dia> dias;

    public Mes(int numero, int anio) {
        this.numero = numero;
        dias = new ArrayList<>();

        GregorianCalendar cal = new GregorianCalendar(anio, numero - 1, 1); // mes-1 porque empieza en 0
        int totalDias = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        for (int i = 1; i <= totalDias; i++) {
            cal.set(Calendar.DAY_OF_MONTH, i);
            int diaSemana = cal.get(Calendar.DAY_OF_WEEK);
            dias.add(new Dia(i, diaSemana));
        }
    }

    public int getNumero() {
        return numero;
    }

    public ArrayList<Dia> getDias() {
        return dias;
    }

    @Override
    public String toString() {
        return "Mes " + numero + " (" + dias.size() + " dias)";
    }
}
