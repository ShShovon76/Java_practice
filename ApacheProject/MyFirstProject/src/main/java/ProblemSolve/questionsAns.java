/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProblemSolve;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author B-14
 */
public class questionsAns {

    public static void main(String[] args) {
//        gradeEx();
//        conditionalSum();
int[][] arr2D = { { 2, 4, 5, 8 }, { 8, 6, 4, 9 } };

int[] arr= {2, 4, 5, 8, 6, 4, 9 };
//    arraysum(arr2D);

       bubbleSort(arr);
    }
    
     public static void bubbleSort(int[] arr){
    
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if(arr[j] > arr[j+1]){
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void Grade() {
        Scanner sc = new Scanner(System.in);

        double n;
        do {
            System.out.print("Enter a Number between (1 - 5) ");
            if (sc.hasNextDouble()) {
                n = sc.nextDouble();
                if (n >= 1 && n <= 5) {
                    break;
                } else {
                    System.out.println("Number out of range! Please enter a number between 1 and 5.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            }
        } while (true);

        if (((n / 5) * 100) >= 60 && ((n / 5) * 100) <= 69) {
            System.out.println(" grade = B");
        } else if (((n / 5) * 100) >= 70 && ((n / 5) * 100) <= 79) {
            System.out.println(" grade = A");
        } else if (((n / 5) * 100) >= 80 && ((n / 5) * 100) <= 100) {
            System.out.println(" grade = A+");
        } else {
            System.out.println(" grade fail ");
        }

    }
    
    public static void gradeEx(){
    Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a percent of number :");
        int per= scanner.nextInt();
        
        if (per >100 ) {
            System.out.println("Grade = Invalid!! ");
        }
        else if (per >= 80 && per <=100 ) {
            System.out.println("Grade = A+ ");
        }else if (per >= 70 ) {
            System.out.println("Grade = A ");
        }else if (per >= 60 ) {
            System.out.println("Grade = B ");
        }else {
            System.out.println("Grade = F ");
        }

    }
  // conditional sum
    public static void conditionalSum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 0 to stop: ");
        int sum = 0;
        int n= sc.nextInt();
        while (n != 0 ) {            
            sum+=n;
            n= sc.nextInt();  
        }
        System.out.println("Sum= "+sum);
    }
    
    // array sum
    public static void arraysum(int[][] arr){
        int sum = 0;
        for (int[] is : arr) {
            for (int i : is) {
                sum+=i;
                System.out.print(i+" ");
            }
            System.out.println();
        }
        System.out.println(" Array sum= "+sum);
    }
    
   
}
