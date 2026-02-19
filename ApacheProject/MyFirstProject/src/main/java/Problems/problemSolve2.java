/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

import static ProblemSolve.fibobacci.fibonacciSeriesRecursive;
import java.util.Arrays;


public class problemSolve2 {
    public static void main(String[] args) {
       
        long n= 15;
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i)+" ");
        }
        
         int[][] arr2D={
            {1,9,91,11,44},
            {0,10,9,9,11},
            {3,23,21,5,20},
            {13,4,45,66,33},
            {11,0,1,20,56}};
         for (int[] is : arr2D) {
             Array2D(is);
        }
    
    }    
    
    public  static long fibonacci(long n) {
        if (n < 0) {
          throw new IllegalArgumentException("Invalid");   
        }
        if (n ==0){
            return 0;
        }
        if (n== 1){
            return 1;
        }
        return fibonacci(n-1) + fibonacci(n-2);
    }
    
    public static void Array2D(int [] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j]> arr[j+1]) {
                    int temp= arr[j];
                  arr[j]=arr[j+1];
                   arr[j+1]=temp;
                }
            }
           
        }
         System.out.println(Arrays.toString(arr));
    }
}
