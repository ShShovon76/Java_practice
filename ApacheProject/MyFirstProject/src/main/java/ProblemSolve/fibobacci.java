/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProblemSolve;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author B-14
 */
public class fibobacci {
    public static void main(String[] args) {
//        fibonacciSeries();

        System.out.print("First 15 fibonacci numbers: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacciSeriesRecursive(i)+" ");
        }

//System.out.println("factorial : "+factorialSeries(8));
        
        
        
 }
     public static long factorialSeries(int n){
         if (n< 0){
          throw new IllegalArgumentException("Invalid!!");
         }
         if (n == 0) {
             return 1;
         }
         return n* factorialSeries( n-1);
     }
    
    
    public static void fibonacciSeries(){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n= sc.nextInt();
        
        int a= 0, b= 1, c=0;
        System.out.print("Fibonacci Series: "+a+" "+b);
        for (int i = 0; i < n; i++) {
            c= a+b;
            System.out.print(" "+c);
            a=b;
            b=c;
        }
    }
    public static long fibonacciSeriesRecursive(long n){
  
        if(n< 0){
            throw new IllegalArgumentException("");
        }
        if (n== 0) {
            return 0;
        }
        if (n==1) {
            return 1;
        }
        return fibonacciSeriesRecursive( n-1)+ fibonacciSeriesRecursive(n-2);
    }
}
