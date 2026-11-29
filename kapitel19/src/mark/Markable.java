package mark;

/**
 * Kapitel 19, Aufgabe 2:
 * Generisches Interface Markable<S> zum Markieren von Objekten.
 * Der Typparameter S legt fest, welchen Typ die Markierung hat.
 */
public interface Markable<S> {
    void setMark(S m);
    S getMark(); 
}