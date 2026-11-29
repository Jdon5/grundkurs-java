package numbers;
import pair.Pair;

/**
 * Kapitel 19, Aufgabe 3:
 * Generische Klasse PairOfNumbers, abgeleitet von Pair<T, U> aus Aufgabe 1.
 * Die Typargumente muessen zu Number kompatibel sein (Typebound extends Number).
 * Die Methode sum() gibt die Summe der beiden Zahlen als double-Zahl zurück.
 */
public class PairOfNumbers<T extends Number, U extends Number> extends Pair<T, U>{

    public double sum(){
        return super.firstValue.doubleValue() + super.secondValue.doubleValue();
    }
}