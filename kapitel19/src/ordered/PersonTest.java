package ordered;

/**
 * Kapitel 19, Aufgabe 9: Test der Methoden aus Ordered
 */
public class PersonTest {

    public static void main(String[] args) {

        Person p1 = new Person("Jesse",12);

        // unterschiedliches Alter
        Person p2 = new Person("Martin",13);

        // gleiches Alter
        Person p3 = new Person("Rodre", 12);

        System.out.println(p1.less(p2));
        System.out.println(p1.lessEqual(p2));
        System.out.println(p1.greater(p2));
        System.out.println(p1.greaterEqual(p2));

        System.out.println(p1.less(p3));
        System.out.println(p1.lessEqual(p3));
        System.out.println(p1.greater(p3));
        System.out.println(p1.greaterEqual(p3));

    }
}