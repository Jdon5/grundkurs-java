package mark;

/**
 * Kapitel 19, Aufgabe 2 – Testklasse:
 * Zeigt den Unterschied zwischen den beiden Implementierungen von Markable:
 * Bei Pair ist die Markierung fest vom Typ String, bei Box wandert der Typ
 * der Markierung mit dem Typparameter T mit.
 */
public class MarkableTest {

    public static void main(String[] args) {
        // Test 1: Pair mit String-Markierung
        Pair<Integer, String> pair = new Pair<>();

        pair.setFirstValue(1);
        System.out.println("pair erster Wert:  " + pair.getFirstValue());  // erwartet -> 1

        pair.setSecondValue("Apfel");
        System.out.println("pair zweiter Wert: " + pair.getSecondValue()); // erwartet -> Apfel

        pair.setMark("Wichtig");
        System.out.println("pair Markierung:   " + pair.getMark());        // erwartet -> Wichtig

        // Test 2: Bei Pair ist die Markierung immer ein String – das compiliert nicht:
        /*
        pair.setMark(42);
        System.out.println(pair.getMark());
        */
        // erwartet -> Compilerfehler: incompatible types: int cannot be converted to String

        // Test 3: Box<Integer> – die Markierung ist ein Integer
        Box<Integer> box1 = new Box<>();
        box1.setValue(4711);
        System.out.println("box1 Inhalt:     " + box1.getValue()); // erwartet -> 4711

        box1.setMark(1);
        System.out.println("box1 Markierung: " + box1.getMark());  // erwartet -> 1

        // Test 4: Bei Box<Integer> ist die Markierung an Integer gekoppelt – das compiliert nicht:
        /*
        box1.setMark("hallo");
        System.out.println(box1.getMark());
        */
        // erwartet -> Compilerfehler: incompatible types: String cannot be converted to Integer

        // Test 5: Box<String> – dieselbe Klasse, jetzt mit String-Markierung
        Box<String> box2 = new Box<>();
        box2.setValue("Hugo Meier");
        System.out.println("box2 Inhalt:     " + box2.getValue()); // erwartet -> Hugo Meier

        box2.setMark("Kunde");
        System.out.println("box2 Markierung: " + box2.getMark());  // erwartet -> Kunde
    }
}