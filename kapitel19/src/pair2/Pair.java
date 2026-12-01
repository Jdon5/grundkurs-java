package pair2;

import java.util.List;

/**
 * Kapitel 19, Aufgabe 8: Pair als Record mit statischen generischen Methoden
 */
public record Pair<A, B>(A firstValue, B secondValue) {

    // erzeugt ein Paar aus zwei Werten
    public static <X,Y> Pair<X, Y> of(X x, Y y){
        return new Pair<>(x,y);
    }

    // erzeugt ein Paar aus einer Liste mit 2 Elementen
    public static <T> Pair<T, T> fromList(List<? extends T> list){
        return new Pair<T,T>(list.getFirst(), list.getLast());
    }

    // wandelt ein Paar in eine Liste um, beide Werte müssen den gleichen Typ haben
    public static <T> List<T> toList(Pair<T, T> pair) {
        return List.of(pair.firstValue(), pair.secondValue());
    }

}