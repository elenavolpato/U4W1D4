package entities;

public class Volontario implements Checkable{
    private String nome;
    private int eta;
    private boolean CV;

    public Volontario(String nome, int eta, boolean CV) {
        this.nome = nome;
        this.eta = eta;
        this.CV = CV;
    }

    @Override
    public void checkIn() {
        System.out.println("Volontario " + nome + " ha iniziato a lavorare");
    }
}
