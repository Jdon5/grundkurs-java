package mark;

/**
 * Kapitel 19, Aufgabe 2:
 * Die Klasse Box<T> aus Kapitel 19.1 implementiert das Interface
 * Markable. Der Typparameter T der Box ist an den Typparameter des
 * Interfaces gekoppelt: Die Markierung hat denselben Typ wie der Inhalt.
 */
public class Box<T> implements Markable<T>{
    private T value;
    private  T mark;

    public void setMark(T mark){
        this.mark = mark;
    } 

    public T getMark() {
        return mark; 
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}