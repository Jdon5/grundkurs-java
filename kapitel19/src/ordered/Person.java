package ordered;
/**
 * Kapitel 19, Aufgabe 9: Person zum Testen von Ordered
 */
public class Person implements Ordered<Person>{

    private int alter;
    private String name;

    public Person(String name, int alter) {
        this.name = name;
        this.alter = alter;
    }

    // vergleicht Personen nach dem Alter
    @Override
    public int compareTo(Person other){
        return Integer.compare(this.alter, other.alter);
    }

    public String toString() {
        return name + " " + alter;

    }
    
    
}