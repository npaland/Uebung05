package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        int n = 100000;
        int digits = 0;
        int [] a = new int [9];
        int m = n;
        int index = 8;

        do {
            int lastDigit = m % 10;
            a[index] = lastDigit;
            m = m / 10;
            index--;
            digits++;
        } while (m > 0);

        System.out.println("Zahl n: " + n);
        System.out.println("Anzahl der Ziffern (digits): " + digits);
        System.out.println("Array a: " + Arrays.toString(a));

    }
}
