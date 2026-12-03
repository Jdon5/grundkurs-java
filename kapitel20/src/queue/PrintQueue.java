package queue;

import java.util.LinkedList;

/**
 * Kapitel20; Aufgabe 3: einfache Druckerwarteschlange nach dem FIFO-Prinzip.
 */
public class PrintQueue {

    // Warteschlange, von außen nur über die Methoden erreichbar
    private LinkedList<Document> queue;

    public PrintQueue() {
        queue = new LinkedList<>(); 
    }

    // stellt ein Dokument hinten in die Warteschlange
    public void addToQueue(Document document) {
        queue.add(document);
    }

    // druckt das erste Dokument udn entfernt es aus der Warteschlange
    public void process() {
        if(!queue.isEmpty()) {
            System.out.println("Druckt...: " + queue.poll());
        } else {
            System.out.println("Warteschlange ist leer");
        }
        
    }
 
}