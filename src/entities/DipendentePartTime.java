package entities;

public class DipendentePartTime extends Dipendente{

    private double oreLavorate;
    private double tariffaOraria;
    public DipendentePartTime(String matricola, double tariffaOraria, double oreLavorate, Dipartimento dipartimento) {
        super(matricola, tariffaOraria, dipartimento);
        this.oreLavorate = oreLavorate;
        this.tariffaOraria = tariffaOraria;
    }

    @Override
    public double calculateSalary() {
        return tariffaOraria * oreLavorate;
    }
}
