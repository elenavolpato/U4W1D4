//Exercise #1 //Write the entities.Dipendente (Employee) class with the following attributes:
//matricola – unique employee identifier
//stipendio – decimal number representing the employee's calculated monthly base salary
//Dipartimento – possible values: [PRODUZIONE, AMMINISTRAZIONE, VENDITE]
//Properties must be accessible only from the entities.Dipendente class and must be readable via appropriate getter methods but not modifiable, except for the Dipartimento property which can be modified by other classes via a setter.
//Instantiate 3 entities.Dipendente objects in main, create an array with them, and iterate over each one printing every employee's matricola.

//Exercise #2 //Extend Exercise 1 by adding 3 additional classes:
//DipendenteFullTime
//DipendentePartTime
//Dirigente
//The entities.Dipendente class must become abstract and the 3 classes above must inherit from it. Each concrete class must implement the calculateSalary() method appropriately for the specific employee type. For example, a full-time employee's salary might be calculated as a fixed monthly salary, while a part-time employee's salary might be calculated based on hours worked.
//In main, create several employee instances (e.g. full-time, part-time, and managers), put them in a single array and calculate their total salaries. Use polymorphism to treat all employees uniformly.



package entities;

public abstract class Dipendente implements Checkable {
    public enum Dipartimento {
        PRODUZIONE,
        AMMINISTRAZIONE,
        VENDITE
    }

    private String matricola;
    private double stipendio;
    private Dipartimento dipartimento;

    public Dipendente (String matricola, double stipendio, Dipartimento dipartimento) {
        this.matricola = matricola;
        this.stipendio = stipendio;
        this.dipartimento = dipartimento;
    }

    // getters
    public String getMatricola() {
        return matricola;
    }

    public double getStipendio() {
        return stipendio;
    }
    public Dipartimento getDipartimento() {
        return dipartimento;
    }
    //setter - only dipartimento
    public void setDipartimento(Dipartimento dipartimento) {
        this.dipartimento = dipartimento;
    }

    public abstract double calculateSalary();

    @Override
    public void checkIn() {
        System.out.println("Dipendente " + matricola + " ha iniziato il suo turno");
    }
}

