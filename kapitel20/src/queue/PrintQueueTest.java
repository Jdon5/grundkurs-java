package queue;

/**
 * Kapitel 20, Aufgabe 2: Test der Druckerwarteschlange.
 */
public class PrintQueueTest {

    public static void main(String[] args) {
        PrintQueue queue = new PrintQueue();

        queue.addToQueue(new Document("Buch1", 12));
        queue.addToQueue(new Document("Buch2", 12));
        queue.addToQueue(new Document("Buch3", 12));

        // Warteschlange ist jetzt leer
        queue.process();
        queue.process();
        queue.process();
        queue.process();
    }
}