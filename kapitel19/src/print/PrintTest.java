package print;
import pair.Pair;

/**
 * Kapitel 19, Aufgabe 4:
 * Die Methode print(Pair<?,?> p) gibt die beiden Werte a und b eines
 * beliebigen Paares in der Form (a, b) aus. Durch den Wildcard-Typ
 * Pair<?,?> sind alle parametrisierten Pair-Typen kompatibel (Bivarianz).
 * Genutzt wird die Klasse Pair<T, U> aus Aufgabe 1.
 */
public class PrintTest {
    public static void print(Pair<?,?> p) {
        System.out.println("("+p.getFirstValue()+", "+ p.getSecondValue()+")");
    }

    public static void main(String[] args) {
        // Test 1: Paar mit zwei gleichen Typen
        Pair<String, String> pair1 = new Pair<>();
        pair1.setFirstValue("Kunde1");
        System.out.print("pair1 <String, String>:  ");
        print(pair1); // erwartet -> (Kunde1, Jesse)

         // Test 2: Paar mit anderen Typen – dieselbe print-Methode
        Pair<String, Integer> pair2 = new Pair<>();
        pair2.setFirstValue("Zwei");
        pair2.setSecondValue(2);
        System.out.print("pair2 <String, Integer>: ");
        print(pair2); // erwartet -> (Zwei, 2)
    }
}