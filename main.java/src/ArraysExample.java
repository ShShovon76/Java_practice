
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;



public class ArraysExample {
    public static void main(String[] args) {
        //--------------- Arrays ---------------------

        // 1 One Dimentional Array

        System.out.println("1. One Dimentional Array");

        int [] numbers= {10,20,30,40,50};


        // Accessing elements
        System.out.println("First element: "+ numbers[0]);
        System.out.println("Array lenth: "+ numbers.length);

        // Modifying an element 

        numbers [2]= 100;
        System.out.println("Modified third element: "+ numbers[2]);

        // interating use of loop
        System.out.println("\n All Element for loop");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]+",");
        }

        // Using for each loop 
        System.out.println("\n All Element for loop Using for each loop");
        for( int i : numbers){
            System.out.println(i+ ", ");
        }

         // Using While loop 
        System.out.println("\n All Element  Using while loop");
        int j = 0;
       
        while( j < numbers.length){
             System.out.print(numbers[j] +", ");
             j++;
        }


              // ----1 Multi Dimentional Array ---------

        System.out.println("\n \n 2. Multi Dimentional Array");

        int [][] matrix ={
            {1,2,3,4,2,4,5},
            {4,5,6,6,7,9,10},
            {7,8,9,10,11,12,13,78,90,100}
        };

        System.out.println(matrix[1][5]);
        matrix [2][8]= 100;
         System.out.println(matrix[2][9]);

            // multi dimentional arary using for each
            System.out.println("\n multi dimentional arary using for each loop");
            for (int[] arr : matrix) {
              for (int num : arr) {
                  System.out.print(num+ ", ");
              }  
              System.out.println();
            }


            // multi dimentional arary using for loop
             System.out.println("\n multi dimentional arary using for loop");
            for (int i = 0; i < matrix.length; i++) {
               for (int k = 0; k < matrix[i].length; k++) {
                   System.out.print(matrix[i][k]+", ");
               }
                System.out.println();
            }

            // 3. Jagged(Ragged) Array


            String [] newNumbers = new String[7];
            newNumbers[0]= "10";
            newNumbers[1]= "20";
            newNumbers[2]= "30";
            newNumbers[3]= "40";
            newNumbers[4]= "50";
            newNumbers[5]= "60";

             System.out.println("\n 3. Jagged(Ragged) Array ");

            int [][] jagged = new int[3][];
            jagged[0]= new int []{1, 3};
            jagged[1]= new int []{1, 3, 4};
            jagged[2]= new int []{1, 3, 5, 6};

            
            // 4. using java.util.Arrays Methods

             System.out.println("\n 4. using java.util.Arrays Methods");
             int[] scores= {88, 55, 77, 99, 66};
            

        System.out.println(Arrays.toString(scores)); 
               
                // Converting array to String
             System.out.println("Scores: "+Arrays.toString(scores));

             String [] names = {"Alice","Bob","Charlie","David","Eve"};

             System.out.println("Names: "+Arrays.toString(names));

             String a = Arrays.toString(names);
             System.out.println("Arrays: "+ a);


               // Sorting Arrays
                Arrays.sort(scores);
                System.out.println("After Sorting Scores AC: "+Arrays.toString(scores));
                Arrays.sort(names, Comparator.reverseOrder());
                System.out.println("After Sorting Scores DC: "+Arrays.toString(names));


                // Sorting int in Desending order

                int[] myArr= {10, 8, 6, 4, 3, 8, 7 };

                Arrays.sort(myArr);
                 System.out.println(" Sorting MyArray: "+Arrays.toString(myArr));

                int[] newArr = new int[myArr.length];

                for (int i = 0; i < myArr.length; i++) {
                    newArr[i]= myArr[myArr.length-i-1];
                }
                System.out.println(" Sorting MyArray DC: "+Arrays.toString(newArr));


                 // Reverse manually
                 int[] myArr2= {10, 8, 6, 4, 3, 8, 7 };

                 Arrays.sort(myArr2);
        for (int i = 0; i < myArr2.length / 2; i++) {
            int temp = myArr2[i];
            myArr2[i] = myArr2[myArr2.length - 1 - i];
            myArr2[myArr2.length - 1 - i] = temp;
        }

        System.out.println("Reverse manually: "+Arrays.toString(myArr2)); 
            

             // 4. using java.util.Arrays Methods
            // ----1 Multi Dimentional Array ---------

       System.out.println("\n1. Multi Dimentional Array");
            String[][] array2D = { {"a","b","c"},{"d","e","f"},{"g","h","i"} };

            System.out.println("Arrays2D "+ Arrays.deepToString(array2D));

             System.out.println("\n2. Multi Dimentional Array Sorting");

       


                // Sorting Arrays 2D

                for (int [] ma : matrix) {
                    Arrays.sort(ma);
                }
                System.out.println("Arrays2D "+ Arrays.deepToString(matrix));


                // Sorting in reverse order

                 Integer [][] matrix2D ={
            {1,2,3,4,2,4,5},
            {4,5,6,6,7,9,10},
            {7,8,9,10,11,12,13,78,90,100}
        };

                 for (Integer [] xy : matrix2D) {
                    Arrays.sort(xy, Collections.reverseOrder());
                }
                System.out.println("Arrays2D DC "+ Arrays.deepToString(matrix2D));

                 // Searching Index number
                System.out.println("\n7. Single Dimentional Array Indexof");
                    int [] myScores ={88,55,77,99,66,67,89,56,56,66};

                    for (int i = 0; i < myScores.length; i++) {
                        if (myScores[i] == 66 ) {
                            System.out.println("Index 0f 66: "+i);
                            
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
                    int index= Arrays.binarySearch(myScores, 99);
                    System.out.println("Index of 99: " + index);


                    int [] top3 = Arrays.copyOf(myScores, 3);
                    System.out.println("Top 3 Scores: "+ Arrays.toString(top3));

                     System.out.println("\n2. Multi Dimentional Array Indexof");

                       Integer [][] matrix2 ={
            {1,2,3,4,2,4,5},
            {4,5,6,6,99,7,9,10},
            {7,8,9,10,11,12,13,78,90,100,99}
        };
             for (int i = 0; i < matrix2.length; i++) {

                for( int l = 0; l< matrix2[i].length; l++){
                        if (matrix2[i][l] == 99 ) {
                            System.out.println("Index 0f 99:  matrix["+i +"]["+l+"]");
                            
                        }
                        }
                    }



    }
}
