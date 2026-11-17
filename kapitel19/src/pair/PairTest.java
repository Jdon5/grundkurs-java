package pair;

/**
 * Kapitel 19, Aufgabe 1 – Testklasse:
 * Testet die generische Klasse Pair<T, U> mit verschiedenen Typkombinationen,
 * mit dem Überschreiben von Werten, mit dem Zustand vor dem Setzen
 * und zeigt die Typsicherheit von Generics.
 */
public class PairTest {
    public static void main(String[] args) {

        // Test 1: zwei unterschiedliche Typen
        Pair<Integer, Double> pair1 = new Pair<>();
        pair1.setFirstValue(123);
        pair1.setSecondValue(0.048);
        System.out.println("pair1 erster Wert:  " + pair1.getFirstValue());  // erwartet -> 123
        System.out.println("pair1 zweiter Wert: " + pair1.getSecondValue()); // erwartet -> 0.048

        // Test 2: zwei gleiche Typen
        Pair<String, String> pair2 = new Pair<>();
        pair2.setFirstValue("jesse");
        pair2.setSecondValue("osei");
        System.out.println("pair2 erster Wert:  " + pair2.getFirstValue());  // erwartet -> jesse
        System.out.println("pair2 zweiter Wert: " + pair2.getSecondValue()); // erwartet -> osei

        // Test 3: Wert überschreiben
        pair1.setFirstValue(456);
        System.out.println("pair1 erster Wert nach Überschreiben: " + pair1.getFirstValue()); // erwartet -> 456

        // Test 4: Getter vor dem Setzen aufrufen
        Pair<String, Integer> pair3 = new Pair<>();
        System.out.println("pair3 erster Wert vor dem Setzen:  " + pair3.getFirstValue());  // erwartet -> null
        System.out.println("pair3 zweiter Wert vor dem Setzen: " + pair3.getSecondValue()); // erwartet -> null

        // Test 5: Typsicherheit – diese Zeile compiliert nicht:
        // pair1.setFirstValue("hallo");
        // erwartet -> Compilerfehler: incompatible types: String cannot be converted to Integer
    }
}