
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.logging.Filter;

public class ArraysExample2 {

    public static void main(String[] args) {

// Searching Index number
        System.out.println("\n7. Single Dimentional Array Indexof");
        int[] myScores = {88, 55, 77, 99, 66, 67, 89, 56, 56, 66};

        for (int i = 0; i < myScores.length; i++) {
            if (myScores[i] == 66) {
                System.out.println("Index 0f 66: " + i);

            }
        }

        for (int i = 0; i < myScores.length; i++) {
            if (myScores[i] == 56) {
                System.out.println("Index of 56: " + i);
            } else if (myScores[i] == 66) {
                System.out.println("Index of 66: " + i);
            }
        }

        Arrays.sort(myScores);
        // Seaching (BinarySearch)
        int index2 = Arrays.binarySearch(myScores, 99);
        System.out.println("Index of 99: " + index2);

        // copying Arrays
        int[] top3 = Arrays.copyOf(myScores, 3);
        System.out.println("Top 3 Scores: " + Arrays.toString(top3));

        System.out.println("\n2. Multi Dimentional Array Indexof");

        // Searching Multi dimentional  Arrays
        Integer[][] matrix2 = {
            {1, 2, 3, 4, 2, 4, 5},
            {4, 5, 6, 6, 99, 7, 9, 10},
            {7, 8, 9, 10, 11, 12, 13, 78, 90, 100, 99}
        };
        for (int i = 0; i < matrix2.length; i++) {

            for (int l = 0; l < matrix2[i].length; l++) {
                if (matrix2[i][l] == 99) {
                    System.out.println("Index 0f 99:  matrix[" + i + "][" + l + "]");

                }
            }
        }

        //Comparing Arrays
        int[] cpy = {55, 66, 77, 88, 99};
        boolean areEqual = Arrays.equals(myScores, cpy);
        System.out.println("Are Score and cpy Equal: " + areEqual);

        // 5. Comparison (for Multi dimentional arrays)
        int[][] deepArr1 = {{1, 2}, {3, 4}};
        int[][] deepArr2 = {{1, 2}, {3, 4}};
        boolean areEqual2 = Arrays.deepEquals(deepArr1, deepArr2);
        System.out.println("Are deepArr1 and cpy deepArr2: " + areEqual2);

        // 6. Filling an array
        int[] filled = new int[5];
        Arrays.fill(filled, 5);
        System.out.println("Filled with 1v: " + Arrays.toString(filled));

        // Fillings a range of indices
        int[] rangeArray = {1, 2, 3, 4, 5};
        Arrays.fill(rangeArray, 1, 3, 0);
        System.out.println("Fill Range Array " + Arrays.toString(rangeArray));

        //12 Converting Array to List
        List<String> strlist = Arrays.asList("aoope", "banana", "chery");
        System.out.println("Converting Array to List " + strlist);

        List<Integer> intList = new ArrayList<>();

        intList.add(50);
        intList.add(100);
        intList.add(120);
        intList.add(150);
        System.out.println("Array as list" + intList);

        Integer[] intArr = new Integer[5];
        intArr[0] = 50;
        intArr[1] = 100;

        intArr[3] = 150;
        intArr[4] = 180;
        System.out.println("Array" + Arrays.toString(intArr));


        System.out.println("\n Sum in a Array");

        // for Loop
        Integer sum = 0;

        // Using sum function
        // sum= Arrays.stream(intArr).filter(Objects::nonNull).mapToInt(Integer:: intValue).sum();

        for (Integer i = 0; i < intArr.length; i++) {
            if (intArr[i] != null) {
                sum += intArr[i];
            }

        }

        System.out.println("Sum " + sum);

        // For each Loop
        Integer total = 0;

        for (Integer a : intArr) {
            if (a != null) {
                total += a;
            }

        }
        System.out.println("Total " + total);

        

    }
}
