package set_op;
import java.util.HashSet;
import java.util.Set;

/**
 * 
 * Kapitel 20, Aufgabe 8: Vereinigung, Durchschnitt und Differenz zweier Mengen
 */


public class MengenOPTest {

    // Vereinigung: alle Elemente aus A und B
    public static <E> Set<E> union(Set<E> setA, Set<E> setB){
        Set<E> set = new HashSet<>(setA);
        set.addAll(setB);

        return set;
    }

    // Durchschnitt: nur Elemente, die in A und B vorkommen
    public static <E> Set<E> intersection(Set<E> setA, Set<E> setB) {
        // Kopie von A, weil retainAll und removeAll die Menge selbst verändern
        Set<E> set = new HashSet<>(setA);
        set.retainAll(setB);

        return set;
    }

    // Differenz: Elemente aus A, die nicht in B vorkommen
    public static <E> Set<E> difference(Set<E> setA, Set<E> setB) {
        Set<E> set = new HashSet<>(setA);
        set.removeAll(setB);

        return set;
    }
    public static void main(String[] args) {
        
        // Set.of ist unveränderlich, deshalb arbeiten die Methoden mit Kopien
        Set<Integer> setA = Set.of(1,2,4,5);
        Set<Integer> setB = Set.of(2,3,5,7);

        System.out.println(union(setA, setB));
        System.out.println(intersection(setA, setB));
        System.out.println(difference(setA, setB));
        
    }
}
