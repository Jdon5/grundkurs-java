package set1;

import java.util.Objects;

/**
 * Kapitel 20, Aufgabe 4: Person mit equals und hashCode, Doppelgänger werden im HashSet erkannt
 */
public class Person {

    private String name;
    private int alter;

    public Person(String name, int alter) {
        this.name = name;
        this.alter = alter;
    }

    // zwei Personen sind gleich, wenn Name und Alter gleich sind
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return alter == person.alter && Objects.equals(name, person.name);
    }

    // Gleiche Attribute wie in equals, damit gleiche Personen den gleichen Hashcode haben
    @Override
    public int hashCode() {
        return Objects.hash(name, alter);
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Alter:  " + alter;
    }



}