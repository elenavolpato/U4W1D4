//Instantiate 3 entities.Dipendente objects in main, create an array with them, and iterate over each one printing every employee's matricola.

import entities.*;

public class Main  {
    public static void main (String[] args) {
        // 3 employees - exercise 1
        //Dipendente d1 = new Dipendente("MAT666", 2.50, Dipendente.Dipartimento.PRODUZIONE);
        //Dipendente d2 = new Dipendente("MAT125", 7.95, Dipendente.Dipartimento.AMMINISTRAZIONE);
        //Dipendente d3 = new Dipendente("MAT783", 1.99, Dipendente.Dipartimento.VENDITE);

        //Dipendente[] dipendenti  = {d1, d2, d3};

        //for(Dipendente d: dipendenti) {
            //System.out.println("Matricola: "+ d.getMatricola());
           // System.out.println("Stipendio: $ "+ d.getStipendio());
           // System.out.println("Dipartimento: "+ d.getDipartimento());
        //}

        Dipendente[] dipendenti = {
                new DipendenteFullTime("MAT578", 2506.31, Dipendente.Dipartimento.PRODUZIONE),
                new DipendentePartTime("MAT498", 80,25.5, Dipendente.Dipartimento.VENDITE),
                new Dirigente("MAT001", 5000, .75, Dipendente.Dipartimento.AMMINISTRAZIONE)
        };

        double total = 0;

        for (Dipendente d: dipendenti) {
            double salary = d.calculateSalary();
            System.out.println("Matricola: " + d.getMatricola() + " Salary: " + salary);
            total += salary;
        }
        System.out.println("Total Salary: " + total);

        Checkable[] tutti = {
                new DipendenteFullTime("MAT001", 2500.00, Dipendente.Dipartimento.PRODUZIONE),
                new Volontario("Mario", 25, true)
        };

        for ( Checkable c: tutti) {
            c.checkIn();}
    }
}
