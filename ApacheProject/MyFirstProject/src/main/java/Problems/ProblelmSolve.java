/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author B-14
 */
public class ProblelmSolve {
    public static void main(String[] args) {
//        int[]arr= {5, 8,9,7,11,3};
//        Arraysort( arr);
//        System.out.println();
//        
        int[][] arr2D={
            {1,9,91,11,44},
            {0,10,9,9,11},
            {3,23,21,5,20},
            {13,4,45,66,33},
            {11,0,1,20,56}};
        Arraysort2D(arr2D);
//         System.out.println();
//         Arraysort2D2(arr2D);
//        oddEvenC();
        
    }
    
    public static void Arraysort(int [] arr){
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                }
            }
        }
        
//        System.out.println(Arrays.toString(arr));
    }
    
     public static void Arraysort2D(int[] [] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length-1-i; j++) {
                  if (arr[i][j]> arr[i][j+1]) {
                    int temp= arr[i][j+1];
                    arr[i][j+1]=arr[i][arr[i].length-1];
                    arr[i][arr[i].length-1]=temp;
                }
               }
                }
         for (int[] is : arr) {
             System.out.println(Arrays.toString(is));
         }
            }
        
     public static void Arraysort2D2(int[] [] arr){
        for (int i = 0; i < arr.length; i++) {
            Arraysort(arr[i]); 
        }

        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }
               
    // handle exception
     
     
     //Odd even check
     public static void oddEvenC(){
         Scanner scanner = new Scanner(System.in);
         System.out.print("Enter a Valid Number: ");
         int n = scanner.nextInt();
         
         if (n%2==0) {
             System.out.println(n+" Is an Even number");
         }else{
         System.out.println(n+" Is an Odd number");
                 }
     }
}
