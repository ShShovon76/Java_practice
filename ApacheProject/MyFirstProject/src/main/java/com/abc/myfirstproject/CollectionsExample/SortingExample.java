/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.CollectionsExample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 *
 * @author B-14
 */
public class SortingExample {
    public static void main(String[] args) {
         System.out.println("Priority Queue Student");
       List<Student> std= new ArrayList<>();
        std.add(new Student("Alice", 95));
        std.add(new Student("Bob", 92));
        std.add(new Student("Parker", 75));
        std.add(new Student("Drake", 94));
        std.add(new Student("Charlie", 85));
        std.add(new Student("Alice", 85));
        
        Collections.sort(std, (a, b)-> b.grade- a.grade);
        System.out.println("Sorted Student "+std);
         Collections.sort(std, (a, b)-> b.name.compareTo(a.name));
        System.out.println("Sorted Student "+std);
        
        //lamba
        
       
         Collections.sort(std, Comparator
            .comparingInt((Student s) -> s.grade).reversed()
            .thenComparing(s -> s.name));
          System.out.println("After sorting by grade then name: " + std);
        
          
    }
    public static void insertionSort (int[] arr){
          for (int i = 1; i < arr.length; i++) {
            int key= arr[i];
            int j= i-1;
              while (j >= 0 && arr[j]> key) {                  
                  arr[j+1] = arr[j];
                  j--;
              }
              arr[j+1]=key;
        }
          }
    
    public static void sectionSort (int[] arr){
          for (int i = 0; i < arr.length-1; i++) {
            int minIdx =i;
              for (int j = i+1; j < arr.length; j++) {
                  if (arr[j] < arr[minIdx]) {
                      minIdx= j;
                  }
              }
            int temp= arr[i];
            arr[i]= arr[minIdx];
            arr[minIdx]= temp;
        }
          }
}
