package set2;

import java.util.HashSet;
import java.util.Set;
/**
 * Kapitel 20, Aufgabe 5: Das Set merkt nicht, wenn eine Objekt nachträglich geändert wird.
 */
public class PersonTest {

    public static void main(String[] args) {
        Set<Person> personen = new HashSet<>();

        Person p1 = new Person("Jesse", 12);
        Person p2 = new Person("Jerome", 28);

        // zwei verschiedene Personen, beide werden eingefügt
        personen.add(p1);
        personen.add(p2);

        System.out.println("Set vor Änderung: " + personen);
        
        // p2 nachträglich so ändern, dass sie p1 gleicht, ohne erneutes add
        p2.setName("Jesse");
        p2.setAlter(12);
        System.out.println("p1 gleich wie p2: " + p1.equals(p2));
        System.out.println("Set nach Änderung: " + personen);

    }
}