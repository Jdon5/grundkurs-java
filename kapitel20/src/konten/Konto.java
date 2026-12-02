package konten;

/**
 * Kapitel 20, Aufgabe 1: Konto mit Kontonummer und Saldo, sortierbar nach Kontonummer.
 */
public class Konto implements Comparable<Konto>{
    private int id;
    private double saldo;

    public Konto(int id, double saldo) {
        this.id = id;
        this.saldo = saldo;
    } 

    public int getId() {
        return id;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setId(int id) {
        this.id = id; 
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo; 
    }

    // vergleicht Konten nach der Kontonummer
    @Override
    public int compareTo(Konto other) {
        return Integer.compare(id , other.id);
    }

    @Override
    public String toString(){
        return id + ": " + saldo; 
    }
}