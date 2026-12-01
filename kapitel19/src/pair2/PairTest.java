package pair2;
import java.util.List;


/**
 * Kapitel 19, Aufgabe 8: Test für die Methoden of, fromList und toList.
 */
public class PairTest {

    public static void main(String[] args) {
        // Paar mit of erzeugen
        Pair<String, Integer> pair1 = Pair.of("Zahl",12);
        System.out.println(pair1.firstValue()+", "+pair1.secondValue());
        
        // Paar aus einer Liste erzeugen
        Pair<String, String> pair2 = Pair.fromList(List.of("Jesse","13"));
        System.out.println(pair2.firstValue()+", "+pair2.secondValue());

        // Paar mit Konstruktor erzeugen und in eine Liste umwandeln
        Pair<String, String> pair3 = new Pair<>("Zahl","15");
        List<String> list = Pair.toList(pair3);
        System.out.println(list.getFirst() + ", " + list.getLast());

    }
}