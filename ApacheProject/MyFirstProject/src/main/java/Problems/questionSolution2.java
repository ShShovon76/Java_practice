/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

import static ProblemSolve.fibobacci.factorialSeries;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author B-14
 */
public class questionSolution2 {
    public static void main(String[] args) {
//        Scanner sc= new Scanner(System.in);
//       
//        System.out.print("Enter a number: "); 
//        long n= sc.nextLong();
//        System.out.println("Fibonacci Series: ");
//        for (long i = 0; i < n; i++) {
//            System.out.print(fibonacciR(i)+" ");
//        }
        
       
//        maxMin();
//        RandomNum();
//            tryCatchExm();
//        System.out.println("Factorial of  5 is: "+ factorialR(5));
//        PrimeN(100);
        primeNum(5);
//        sc.close();
    }
    
    
    // fibonacci
    public static long fibonacciR(long n){
        if (n < 0){
         throw new IllegalArgumentException("Invalid!!");
        }
        if (n== 0) {
            return 0;
        }
        if (n== 1) {
            return 1;
        }
        return fibonacciR(n-1)+fibonacciR(n-2);
    }
    
    // Recursive factorial
    
    public static long factorialR(int n) {
        
        if (n< 0){
          throw new IllegalArgumentException("Invalid!!");
         }
         if (n == 0 || n== 1) {
             return 1;
         }
         return n* factorialSeries((n-1));
    }
    
    // Max min from n 
    
    public static void maxMin( ) {
        
         Scanner sc= new Scanner(System.in);
          System.out.print("Enter  numbers separated by comma: ");
          String valString= sc.nextLine();
          
          String[] strArray= valString.split(",");
          
        int max= Integer.parseInt(strArray[0]);
        int min = Integer.parseInt(strArray[0]);
        for (String i : strArray) {
            int val = Integer.parseInt(i.trim());
            if (max < val) {
                max=val;
            }
            if (min > val) {
                min=val;
            }
        }
        
        System.out.println("Max = "+ max + " Min = "+ min);
    }
    
    // Random Numbers
    
    public static void RandomNum() {
        Set<Integer> num= new TreeSet<>();
        Random rand= new Random();
        while (num.size() <10) {            
            num.add(rand.nextInt(100));
        }
        System.out.println("10 Unique Random numbers: "+ num);
    }
    
    // try catch Example
    public static void tryCatchExm() {
        try {
            int n = 10/0;
        } catch (ArithmeticException e) {
            System.out.println("Try Catch: "+e.getMessage());
        } finally {
            System.out.println("I am finally block");
        }
    }
    
    // Prime to n
    public static void PrimeN(int n) {
        int count= 0;
        for (int i = 2; i <= n; i++) {
          boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i%j == 0) {
                    isPrime= false;
                    break;   
                }
            }
             if (isPrime) {
                    System.out.print(i+" ");
                    count++;
                }
        }
        System.out.println("Total: "+count);
    }
    
    public static void primeNum(int n) {
       
        boolean isPrime= true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n%i == 0){ 
               isPrime= false;
            break;
            }
        }
        if (isPrime) {
            System.out.println(n+ " is a prime Number");
        }
        else  System.out.println(n+ " is not a prime Number");
    }
}
