package kontakt;

import java.util.Arrays;

/**
 * Kapitel 19, Aufgabe 7: Test für die Sortierung der Kontakte.
 */
public class KontaktTest {

    public static void main(String[] args) {
        Kontakt k1 = new Kontakt("Jesse","Osei","0157");
        Kontakt k2 = new Kontakt("Jean","Tagro","0256");
        Kontakt k3 = new Kontakt("Brevi","Tulanda","9987");
        Kontakt k4 = new Kontakt("Jerome","Osei","0122");


        Kontakt[] kontakte = {k1, k2, k3, k4};

        //Arrays.sort nutzt zum Sortieren die implementierte compareTo-Methode
        Arrays.sort(kontakte);

        System.out.println("Test1");
        for(Kontakt i: kontakte ){
            System.out.println(i);
        }

        // gleicher Nachname somit vergleich beider Vornamen
        System.out.println("Test2");
        if(k1.compareTo(k4)<0){
            System.out.println(k1);
        } else {
            System.out.println(k4);
        }
    }
}