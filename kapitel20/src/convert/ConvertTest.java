package convert;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

/**
 * Kapitel 20, Aufgabe: Liste in eine Menge umwandeln und wieder zurück
 */
public class ConvertTest {

    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("Jesse");
        list1.add("Jerome");
        list1.add("Jonas");
        // Duplikat, um den Unterschied zwischen Liste und Menge zu zeigen
        list1.add("Jesse");

        // Liste -> Menge, Duplikate werden dabei entfernt
        Set<String> set = new HashSet<>(list1);

        // Menge -> Liste, die Reihenfolge ist nicht garantiert
        List<String> list2 = new ArrayList<>(set);

        System.out.println("List: " + list1);
        System.out.println("List -> Set: " + set);
        System.out.println("Set -> List: " + list2);

        
        

    }
}