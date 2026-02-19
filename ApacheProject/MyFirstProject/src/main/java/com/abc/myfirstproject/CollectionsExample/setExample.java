/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.CollectionsExample;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author B-14
 */
public class setExample {
    public static void main(String[] args) {
        
        HashSet<String> hashSet= new HashSet<>();
        
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Orange");
        hashSet.add("Apple");
        hashSet.add(null);
        
        
        System.out.println("HashSet :"+ hashSet);
        
        System.out.println("");
        //Linked HashSet
        LinkedHashSet<String> linkedhashSet= new LinkedHashSet<>();
        
        linkedhashSet.add("Zebra");
        linkedhashSet.add("Banana");
        linkedhashSet.add("Orange");
        linkedhashSet.add("Apple");
        linkedhashSet.add(null);
        linkedhashSet.add("Cherry");
        
        
        System.out.println("LinkedHashSet :"+ linkedhashSet);
        for (String string : linkedhashSet) {
            System.out.print(" "+string);
        }
        
        System.out.println("");
        
        // Tree HashSet
        Set<String> treeSet= new TreeSet<>();
        
        treeSet.add("Zebra");
        treeSet.add("2zebra");
        treeSet.add("banana");
        treeSet.add("Orange");
        treeSet.add("Apple");
        treeSet.add("Cherry");
        
        
        System.out.println("TreeSet :"+ treeSet);
        for (String string : treeSet) {
            System.out.print(" "+string);
    }
        
        System.out.println("");
        // Union Set
        
        Set<Integer> set1 = new LinkedHashSet<>(Arrays.asList(1,2,10,4,5));
        Set<Integer> set2 = new LinkedHashSet<>(Arrays.asList(4,9,6,7,8));
        
        Set<Integer> union= new LinkedHashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union set1 and set2 "+union);
        
}

}
