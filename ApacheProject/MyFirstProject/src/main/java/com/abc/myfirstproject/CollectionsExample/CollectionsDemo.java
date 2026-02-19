/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.CollectionsExample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author B-14
 */
public class CollectionsDemo {
    public static void main(String[] args) {
        System.out.println("=== List Example (Arraylist)===");
        
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Apple");
       fruits.add("Date");
        
        
        System.out.println("List "+fruits);
        System.out.println("Element at index 1 "+fruits.get(1));
        
        fruits.remove("Apple");
        fruits.set(1, "Mango");
        System.out.println("Modified List: "+fruits);
        
        //Adding Element at specific index
        fruits.add(2, "Cherry");
        // checking if exits
        System.out.println("Contains Date "+ fruits.contains("Date"));
        
        // Size of ArrayList
        System.out.println("Size: "+fruits.size());
        
        //checking if empty
        System.out.println("Is empty: "+fruits.isEmpty());
        
        // Iterating usig for each loop
        
        System.out.println("For-each loop ");
        for (String fruit : fruits) {
            System.out.print(fruit+" ");
        }
        
        System.out.println("");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.print(fruits.get(i)+" ");
        }
        System.out.println("");
        // Iterating using iterator
        
        System.out.println("Iterator ");
        
        // boolean hasNext();
        // E next();
        // void remove();
        Iterator<String> iterator= fruits.iterator();
        while (iterator.hasNext()) {
            String fruit=iterator.next();
             
            if (fruit.equals("Mango")) {
                iterator.remove();
            }
            else{
                System.out.print(fruit+" ");
            }
        }
        System.out.println();
        
        // Index of element
        
        fruits.add("Date");
        System.out.println("List After adding onother Date "+ fruits);
        System.out.println("Index of Date : "+ fruits.indexOf("Date"));
        System.out.println("Last Index of Date "+ fruits.lastIndexOf("Date"));
        
        
        // SubFruits
        
        List<String> sublist= fruits.subList(1, 3);
        System.out.println("Full List: "+fruits);
        System.out.println("SubList " +sublist);
        
        // Converting to Array
        
        String [] array= fruits.toArray(new String[0]);
        System.out.println("Array: "+Arrays.toString(array));
       
        
        // sorting
        Collections.sort(fruits);
        System.out.println("Sorted List: "+fruits);
        
        //reverse sort
        Collections.sort(fruits, Collections.reverseOrder());
        System.out.println("Reversed List: "+fruits);
        
        
        // Shaffling
        Collections.shuffle(fruits);
        System.out.println("Shaffeled List: "+fruits);
        
        
        // Fruits.clearing
        
        fruits.clear();
        System.out.println("");
        System.out.println("After clear: "+fruits);
        System.out.println("Is empty now: "+fruits.isEmpty());
        
        // Adding All elements from another fruits
        ArrayList<String> newList= new ArrayList<>(Arrays.asList("Mango", "Papaya"));
        newList.add("Abc");
        fruits.addAll(newList);
//        fruits.addAll(0, fruits);
        System.out.println("After addAll: "+fruits);
        
        //RetainAll
//         ArrayList<String> filterlist= new ArrayList<>(Arrays.asList("Mango", "Papaya"));
//         fruits.retainAll(filterlist);
//         System.out.println("After retainAll(): "+fruits);
//         
//         // removeAll
//         fruits.removeAll(filterlist);
//         System.out.println("After removeAll: "+fruits);
         
         // clone (Shallow copy)
         ArrayList<String> cloneList = (ArrayList<String>) fruits.clone();
         System.out.println("Cloned Fruits: "+cloneList);
         fruits.remove(0);
         System.out.println("Cloned Fruits2: "+cloneList);
         
         // Ensure capacity 
         cloneList.ensureCapacity(20);
         
    }
}
