package set1;

/**
 * Kapitel20, Aufgabe 4: Person ohne equals und hashCode zum Vergleich.
 */
public class PersonOhne {
    private String name;
    private int alter;

    public PersonOhne(String name, int alter) {
        this.name = name;
        this.alter = alter;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Alter:  " + alter;
    }

}