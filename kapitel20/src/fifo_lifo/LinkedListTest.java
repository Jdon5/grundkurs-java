package fifo_lifo;

import java.util.LinkedList;

/**
 * Kapitel 20; Aufgabe 2: LinkedList als LIFO- und als FIFO-Speicher
 */
public class LinkedListTest {

    public static void main(String[] args) {

        
        // LIFO: push legt vorne ab, pop nimmt vorne weg, das letzte kommt zuerst raus
        LinkedList<String> list1 = new LinkedList<>();
        list1.push("James3");
        list1.push("James2");
        list1.push("James1");

        // Liste ausgeben und dann ein Element entnehmen, bis die Liste leer ist
        while(!list1.isEmpty()) {
            System.out.println("LIFO: " + list1);
            System.out.println(list1.pop());
            
        }

        // FIFO: add hängt hinten an,poll nimmt vorne weg, das Erste kommt zuerst raus
        LinkedList<String> list2 = new LinkedList<>();
        list2.add("James3");
        list2.add("James2");
        list2.add("James1");
        
        while(!list2.isEmpty()) {
            System.out.println("FIFO: " + list2);
            System.out.println(list2.poll());
            
        }

        
    }
}