package p3;

import java.util.Arrays;

public class P3_main {
    public static void main(String[] args) {
        int [][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(Arrays.deepToString(matrix));

        System.out.println("Ausgabe a):");
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[i].length; j++){
                matrix[i][j] = matrix[i][j] + 1;
            }
        }
        System.out.println(Arrays.deepToString(matrix));

        System.out.println("Ausgabe b):");
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++){
                sum = sum + matrix[i][j];
            }
        }
        System.out.println("Die Summe aller Matrixeinträge:" + sum);

        System.out.println("Ausgabe c):");

    }
}
