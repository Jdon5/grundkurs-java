package mark;
/**
 * Kapitel 19, Aufgabe 2:
 * Die Klasse Pair<T, U> aus Aufgabe 1 implementiert das Interface
 * Markable mit dem festen Typargument String. Die Markierung ist
 * damit immer ein String, unabhängig von den Typen T und U.
 */
public class Pair<T, U> implements Markable<String>{
    protected T firstValue;
    protected U secondValue;
    protected String mark;

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getMark() {
        return mark;
    }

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
