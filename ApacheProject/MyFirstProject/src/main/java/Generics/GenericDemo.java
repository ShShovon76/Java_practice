/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Generics;

import java.util.ArrayList;

/**
 *
 * @author B-14
 */
public class GenericDemo {
    public static void main(String[] args) {
//        Box<String, Integer> stringBox= new Box<>();
//        stringBox.setxValue("Hello Generics");
//        stringBox.setyValue(100);
//        
//        System.out.println(stringBox.getxValue());
//        System.out.println(stringBox.getyValue());
//        
//          Box< Integer, Boolean> intBox= new Box<>();
//          intBox.setxValue(100);
//          intBox.setyValue(true);
//          
//          System.out.println(intBox.getxValue());
//          System.out.println(intBox.getyValue());
          
          ArrayList<Integer> arrlist1= new ArrayList<>();
          arrlist1.add(20);
          arrlist1.add(30);
          arrlist1.add(40);
          int[] arr= {2, 8,6,7};
          double[] arr2= {2.5, 8.7,6.4,7.3};
           Double[] arr3= {2.5, 8.7,6.4,7.3};
            Float[] arr4= {2.5f, 8.7f,6.4f,7.3f};
//          System.out.println("Average1 "+Avarage(arr));
//          System.out.printf("Average2 %.3f",AvarageD(arr2));
        System.out.printf("Average %.2f\n",calculateAverage(arr3) );
        System.out.printf("Average %.2f\n",calculateAverage(arr4) );
        System.out.println("Average "+calculateAverage(arrlist1) );
    }
    
    public static <T extends Number> double calculateAverage(T[] numbers){
     double sum= 0.0;
        for (T number : numbers) {
            sum+=number.doubleValue();
        }
    return sum/numbers.length;
    }
    public static <T extends Number> double calculateAverage(ArrayList<T> numbers){
     double sum= 0.0;
        for (T number : numbers) {
            sum+=number.doubleValue();
        }
    return sum/numbers.size();
    }
    
    public static double Avarage(int[] avg){
        double sum= 0;
        for (int i : avg) {
           sum+=i / avg.length; 
        }
    return sum;
    }
    
    public static double AvarageD(double[] avg){
        double sum= 0;
        for (double i : avg) {
           sum+=i / avg.length; 
        }
    return sum;
    }
}
