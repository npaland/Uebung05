package h1;

import java.util.Arrays;

public class H1alternative_main {
    public static void main(String[] args) {
        int [] myArray = {5,6,7,10};
        int temp;
        int left = 0;
        int right = myArray.length -1;

        System.out.println("Ursprüngliches Array: " + Arrays.toString(myArray));

        while (left < right) {
            temp = myArray[left];
            myArray[left] = myArray[right];
            myArray[right] = temp;
            left++;
            right--;
        }
        System.out.println("Neues Array: " + Arrays.toString(myArray));

    }
}
