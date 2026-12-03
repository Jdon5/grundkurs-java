package queue;

/**
 * Kapitel 20, Aufgabe 3: Dokument mit Titel und Seitenanzahl. 
 */
public class Document {

    private String titel;
    private int seitenAnzahl;

    public Document(String titel, int seitenAnzahl) {
        this.titel = titel;
        this.seitenAnzahl = seitenAnzahl;
    }

    @Override
    public String toString() {
        return "Titel: " +titel + " Seitenanzahl: " + seitenAnzahl; 
    }

}