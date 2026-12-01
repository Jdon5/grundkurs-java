package sum2;
import pair.Pair;

/**
 * Kapitel 19 Aufgabe6: sum() addiert die beiden Werte eines Paares.
 * Diesmal als generische Methoode ohne Wildcards
 */
public class SumTest {

    public static <T extends Number, U extends Number> double sum(Pair<T, U> p) {
        return p.getFirstValue().doubleValue() + p.getSecondValue().doubleValue();
    }

    public static void main(String[] args) {
        // Double und Integer
        Pair<Double, Integer> pair1 = new Pair<>();
        pair1.setFirstValue(1.5);
        pair1.setSecondValue(4);
        System.out.println(sum(pair1));

        // Integer und Integer
        Pair<Integer, Integer> pair2 = new Pair<>();
        pair2.setFirstValue(1);
        pair2.setSecondValue(4);
        System.out.println(sum(pair2));

        // compilliert nicht, String ist keine Zahl
        /*
        Pair<String, Integer> pair3 = new Pair<>();
        pair3.setFirstValue("Jesse");
        pair3.setSecondValue(4);
        System.out.println(sum(pair3));
        */ 
        
    }
}