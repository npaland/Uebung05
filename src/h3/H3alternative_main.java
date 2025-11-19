package h3;

import java.util.Arrays;

public class H3alternative_main {
    public static void main(String[] args) {

        int [][] einheiten = {{50000,20000,10000,5000,2000,1000,500,200,100,50,20,10,5,2,1}, {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}};
        int input = 6279;
        int originalInput = input;

        for (int i = 0; i < 15; i++) {
            int aktuellerWert = einheiten[0][i];
            int anzahl = 0;
            while (input >= aktuellerWert) {
                input = input - aktuellerWert;
                anzahl++;
            }
            einheiten[1][i] = anzahl;
            //input = input % aktuellerWert;
        }
        System.out.println("Ursprünglicher Betrag: " + originalInput + " Cent");
        System.out.println();
        System.out.println("Benötigte Stückzahlen:");
        System.out.println(Arrays.toString(einheiten[1]));
    }
}
