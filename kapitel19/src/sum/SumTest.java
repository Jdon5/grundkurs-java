package sum;
import pair.Pair;

/**
 * SumTest
 */
public class SumTest {

    public static double sum(Pair<? extends Number, ? extends Number> p) {
        return p.getFirstValue().doubleValue() + p.getSecondValue().doubleValue();
    }

    public static void main(String[] args) {
        Pair<Double, Integer> pair1 = new Pair<>();
        pair1.setFirstValue(1.5);
        pair1.setSecondValue(4);
        System.out.println(sum(pair1));

        Pair<Integer, Integer> pair2 = new Pair<>();
        pair2.setFirstValue(1);
        pair2.setSecondValue(4);
        System.out.println(sum(pair2));

        /*
        Pair<String, Integer> pair3 = new Pair<>();
        pair3.setFirstValue("Jesse");
        pair3.setSecondValue(4);
        System.out.println(sum(pair3));
        */ 
        
    }

    
}