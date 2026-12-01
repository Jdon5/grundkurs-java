package kontakt;

/**
 * Kapitel 19, Aufgabe 7. Ein Kontakt mit Vorname, Nachname und Telefonnummer, 
 * der sortiert werden kann
 */
public class Kontakt implements Comparable<Kontakt> {
    private String vorname;
    private String nachname;
    // String statt int, sonst gehen führende Nullen verloren
    private String telNr;

    public Kontakt(String vorname, String nachname, String telNr) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.telNr = telNr;
    }

    // sortiert erst nach Nachname, bei gleichem Nachnamen nach Vorname
    @Override
    public int compareTo(Kontakt other) {
        int lastNameCompare = this.nachname.compareTo(other.nachname);

        // wenn die Nachnamen verschieden sind, steht das Ergebnis schon fest
        if(lastNameCompare !=0 ){
            return lastNameCompare;
        }

        return this.vorname.compareTo(other.vorname);
    }

    @Override
    public String toString(){
        return vorname + " " + nachname + " " + telNr; 
    }
}