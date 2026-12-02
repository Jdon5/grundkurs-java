package konten;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List; 

/**
 * Kapitel 20, Aufgabe 1: Konten in einer ArrayList speichern und mit Collection.sort sortieren
 */
public class KontoTest {

    public static void main(String[] args) {
        Konto k1 = new Konto(1, 1200);
        Konto k2 = new Konto(2, 1500);
        Konto k3 = new Konto(3, 2000);

        List<Konto> list1 = new ArrayList<>();
        // absichtlich in  umgekehrter Reihenfolge einfügen
        list1.add(k3);
        list1.add(k2);
        list1.add(k1);

        // unveränderliche Kopie, um die Reihenfolge vor dem Sortieren zu sehen
        List<Konto> list2 = List.copyOf(list1);

        // sortiert list1 aufsteigend mit compareTo
        Collections.sort(list1);

    
        System.out.println(list1);
        System.out.println(list2);

    }
}