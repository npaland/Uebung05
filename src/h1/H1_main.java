package h1;

import java.util.Arrays;

public class H1_main {
    public static void main (String[] args) {

        int [] myArray = {5,6,7,10};
        int temporary;
        System.out.println("Ursprüngliches Array: " + Arrays.toString(myArray));

        for (int i = 0; i < myArray.length /2; i++) {
            int rechterIndex = myArray.length -1-i;
            temporary = myArray[i];
            myArray[i] = myArray[rechterIndex];
            myArray[rechterIndex] = temporary;
        }
        System.out.println("Neues Array: " + Arrays.toString(myArray));
    }
}
