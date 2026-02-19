/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProblemSolve;

import java.util.Scanner;

/**
 *
 * @author B-14
 */
public class ExceptionEx {
    
    public static void main(String[] args) {
        Truck t1 = new Truck(40000, "red", 3000);
         Truck t2 = new Truck(40000, "Yellow", 1000);
         
         System.out.println("Price: 1  "+ t1.getPurchagePrice());
         System.out.println("Price: 2  "+ t2.getPurchagePrice());
         
         getmaxMin();
        
    }
    
//     public static void arithmaticExample(){
//        try {
//            int result = 10/0;
//        } catch (ArithmeticException e) {
//            e.printStackTrace();
//        }
//    }
     
     public static void getmaxMin(){
         Scanner sc= new Scanner(System.in);
         System.out.println("Enter a number 5 number separated by commas: ");
         String input = sc.nextLine();
         String[] numbers= input.split(",");
         
          if (numbers.length != 5) {
            System.out.println("Please enter exactly 5 numbers.");
              sc.nextLine();
            return;
        }
         
         int min = Integer.MAX_VALUE;
         int max = Integer.MIN_VALUE;
         
         for (String number : numbers) {
             int num = Integer.parseInt(number.trim());
               if (num < min) {
             min= num;
         }
          if (num > max) {
             max= num;
         }
         }
         
       
         System.out.println("Max: "+max);
         System.out.println("Min: "+min);
         
     }
}
