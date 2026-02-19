import java.util.Arrays;
import java.util.Collections;

public class ArrayPractice {
    public static void main(String[] args) {
         System.out.println("\nPractice");

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println(numbers[2]);
        System.out.println(Arrays.toString(numbers));
        for (int a : numbers) {
            System.out.print(a + ", ");
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i] + ", ");
        }

        System.out.println("\n All Element  Using while loop");

        int j = 0;

        while (j < numbers.length) {
            System.out.print(numbers[j] + ", ");
            j++;
        }

        System.out.println("\n \n 2. Multi Dimentional Array");

        int[][] matrix = {
            {1, 2, 3, 4, 2, 4, 5},
            {4, 5, 6, 6, 7, 9, 10},
            {7, 8, 9, 10, 11, 12, 13, 78, 90, 100}
        };

        System.out.println(matrix[1][3]);
        System.out.println(matrix[2].length);
        for (int[] b : matrix) {
            for (int num : b) {
                System.out.print(num + ", ");
            }
            System.out.println();
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int k = 0; k < matrix[i].length; k++) {
                System.out.print(matrix[i][k] + ", ");
            }
            System.out.println();
        }

        System.out.println("\n 3. Jagged(Ragged) Array ");

        int[][] jgg = new int[3][];
        jgg[0] = new int[]{1, 2, 3};
        jgg[1] = new int[]{1, 4, 3};

        // Sorting int in Desending order
        int[] myArr = {10, 8, 6, 4, 3, 8, 7};

        int[] newArr = new int[myArr.length];

        System.out.println("\n Shorting  Array ");

        int[] ab = {7, 15, 9, 10, 111, 12, 13, 8, 90, 100};

        Arrays.sort(ab);
        System.out.println(" Sorting Array int aC: " + Arrays.toString(ab));

        int[] newAb = new int[ab.length];

        for (int i = 0; i < ab.length; i++) {
            newAb[i] = ab[newAb.length - 1 - i];
        }
        System.out.println(" Sorting Array int DC: " + Arrays.toString(newAb));

        // for each Loop
        int index = ab.length - 1;
        for (int x : ab) {
            newAb[index--] = x;
        }
        System.out.println("Sorting Array in Descending Order: " + Arrays.toString(newAb));

        Integer[] bc = {4, 55, 6, 71, 7, 91, 10};
        Arrays.sort(bc);
        Arrays.toString(bc);
        System.out.println(" Sorting Array integer AC: " + Arrays.toString(bc));
        Arrays.sort(bc, Collections.reverseOrder());
        System.out.println(" Sorting Array integer DC: " + Arrays.toString(bc));

        String[] names = {"Charlie", "Alice", "David", "Eve", "Bob"};
        Arrays.sort(names);
        System.out.println(" Sorting Array String AC: " + Arrays.toString(names));
        Arrays.sort(names, Collections.reverseOrder());
        System.out.println(" Sorting Array String DC: " + Arrays.toString(names));
    }
}
