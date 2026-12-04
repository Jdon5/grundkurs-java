package doppelt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Kapitel20, Aufgabe 7: Duplikate in einer Liste finden und zählen, wie oft jedes Element vorkommt.
 */
public class DoppeltTest {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(3);
        list.add(4);

        // a) Liste in eine Menge umwandeln, Duplikate fallen dabei weg
        Set<Integer> set = new HashSet<>(list);

        // ist die Menge kleiner als die Liste, gab es Duplikate
        if(set.size() != list.size()) {
            System.out.println("Duplikate enthalten");
        } else {
            System.out.println("Keine Duplikate");
        }

        // b) Map zählt, wie oft jede Zahl vorkommt (Zahl -> Anzahl)
        Map<Integer, Integer> map = new HashMap<>();
        Iterator<Integer> listIterator = list.iterator();
        

        while(listIterator.hasNext()) {
            Integer next = listIterator.next();
            // bisherige Anzahl holen, beim ersten Auftreten 0
            int aktuell = map.getOrDefault(next, 0);
            map.put(next, aktuell+1);
        }

        System.out.println("Anzahl je Element: " + map);
    }

}