package set1;
import java.util.HashSet;
import java.util.Set;

/**
 * 
 * Kapitel 20, Aufgabe 4: Vergleich HashSet mit und Ohne equals/hashcode
 */

public class PersonTest {
    public static void main(String[] args) {

        // mit equals und hashCode: der Doppelgänger wird nicht eingefügt
        Person p1 = new Person("jesse", 12);
        Person p2 = new Person("jesse", 12);
        Set<Person> personenSet = new HashSet<>();
        personenSet.add(p1);
        personenSet.add(p2);


        // ohne equals und hashCode: beide landen im Set 
        PersonOhne p01 = new PersonOhne("Jerome", 12);
        PersonOhne p02 = new PersonOhne("Jerome", 12);
        Set<PersonOhne> personenOhneSet = new HashSet<>();
        personenOhneSet.add(p01);
        personenOhneSet.add(p02);


        System.out.println(personenSet);
        System.out.println(personenOhneSet);



    }
}
