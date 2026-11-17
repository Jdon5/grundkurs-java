package pair;
/**
 * Kapitel 19, Aufgabe 1:
 * Generische Klasse Pair<T, U>, die Werte zweier (möglicherweise
 * unterschiedlicher) Typen aufnehmen kann. Die Werte können über
 * get-Methoden abgefragt werden. Die Instanzvariablen sind protected,
 * damit abgeleitete Klassen (z. B. PairOfNumbers in Aufgabe 3) darauf
 * zugreifen können.
 */
public class Pair<T, U> {
    protected T firstValue;
    protected U secondValue;

    public void setFirstValue(T value) {
        firstValue = value;
    }

    public void setSecondValue(U value) {
        secondValue = value; 
    }

    public T getFirstValue() {
        return firstValue; 
    }

    public U getSecondValue() {
        return secondValue; 
    }


}
