package ordered;

/**
 * Kapitel 19, Aufgabe 9: erweitert Comparable um die Vergleichsmethoden
 * less, lessEqual, greater und greaterEqual.e
 */
public interface Ordered<T> extends Comparable<T> {
    
    // alle Methoden nutzen compareTo der Klasse, die das Interface implementiert
    default boolean less(T other){
        return (this.compareTo(other) < 0);
    }

    default boolean lessEqual(T other){
        return (this.compareTo(other) <= 0);
    }

    default boolean greater(T other){
        return (this.compareTo(other) > 0);
    }

    default boolean greaterEqual(T other){
        return (this.compareTo(other) >= 0);
    }
    
}