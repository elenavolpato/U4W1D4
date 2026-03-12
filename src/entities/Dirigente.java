package entities;

public class Dirigente extends Dipendente{
    private double tasseFortuna;
    public Dirigente(String matricola, double stipendio, double tasseFortuna, Dipartimento dipartimento) {
        super(matricola, stipendio, dipartimento);
        this.tasseFortuna = tasseFortuna;
    }

    @Override
    public double calculateSalary() {
        return getStipendio() * tasseFortuna; //monthly salary
    }
}
