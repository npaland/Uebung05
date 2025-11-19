package p2;

public class P2_main {
    public static void main(String[] args) {
        int [] numbers = {1,-8000,5};
        int max = 7;
        int minIndex = 2;

        max = numbers[0];
        minIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max){
                max = numbers[i];
                minIndex = i;
            }
        }
        System.out.println("maximaler Wert (max): " + max);
        System.out.println("kleinster Index von max (minIndex): " + minIndex);
    }
}
