package set2;
import java.util.Objects;


/**
 * Kapitel20, Aufgabe 5: Person mit Settern, damit sie nach dem Einfügen ins Set geändert werden kann
 */
public class Person {

    private String name; 
    private int alter;

    public Person(String name, int alter) {
        this.name = name;
        this.alter = alter;
    }

    // Setter, um eine Person nachträglich zu ändern
    public void setName(String name) {
        this.name = name;
    }

    public void setAlter(int alter) {
        this.alter = alter;
    }

    // zwei Personen sind gleich, wenn Name und Alter gleich sind
    @Override 
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Person person)) return false;
        return alter == person.alter && Objects.equals(name, person.name);
    }

    // gleiche Attribute wie in equals
    @Override
    public int hashCode() {
        return Objects.hash(name,alter);
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Alter: " + alter; 
    }
}