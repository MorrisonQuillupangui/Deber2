
package deber2;

/**
 *
 * @author LENOVO
 */
public class Dia {
    private int dia;
    private int diasSemana;

    public Dia(int dia, int diasSemana) {
        this.dia = dia;
        this.diasSemana = diasSemana;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getDiasSemana() {
        return diasSemana;
    }

    public void setDiasSemana(int diasSemana) {
        this.diasSemana = diasSemana;
    }

    @Override
    public String toString() {
        return "Dia{" + "dia=" + dia + ", diasSemana=" + diasSemana + '}';
    }
    
    
    

}
