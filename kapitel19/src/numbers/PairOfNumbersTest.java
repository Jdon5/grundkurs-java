package numbers;

/**
 * Kapitel 19, Aufgabe 3 – Testklasse:
 * Testet die Summen-Methode von PairOfNumbers mit gleichen und gemischten
 * Zahltypen und zeigt, dass Typen, die nicht zu Number kompatibel sind,
 * vom Compiler abgelehnt werden.
 */
public class PairOfNumbersTest {

    public static void main(String[] args) {
        // Test 1: zwei Integer
        PairOfNumbers<Integer, Integer> pair1 = new PairOfNumbers<>();
        pair1.setFirstValue(3);
        pair1.setSecondValue(4);
        System.out.println("pair1 Summe (3 + 4):   " + pair1.sum()); // erwartet -> 7.0

        // Test 2: Integer und Double gemischt
        PairOfNumbers<Integer, Double> pair2 = new PairOfNumbers<>();
        pair2.setFirstValue(3);
        pair2.setSecondValue(1.5);
        System.out.println("pair2 Summe (3 + 1.5): " + pair2.sum()); // erwartet -> 4.5

        // Test 3: String ist nicht zu Number kompatibel – das compiliert nicht:
        /*
        PairOfNumbers<String, Integer> pair3 = new PairOfNumbers<>();
        */
        // erwartet -> Compilerfehler: type argument String is not within bounds of type-variable T
    }
}