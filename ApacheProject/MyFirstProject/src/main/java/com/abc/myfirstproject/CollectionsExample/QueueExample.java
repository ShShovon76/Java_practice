/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.CollectionsExample;

import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 *
 * @author B-14
 */
public class QueueExample {
    public static void main(String[] args) {
        //======== Queue Example==========
        System.out.println("===Queue Emample===");
        Queue<String> queue= new LinkedList<>();
        
        queue.add("One");
        queue.add("Two");
        queue.add("Three");
        queue.add("Four");
        System.out.println("Queue: "+queue);
        
        // peek (head without removing)
        System.out.println("Head Element peek: "+queue.peek());
        
        // poll element
        System.out.println("Head Element peek: "+queue.poll());
        System.out.println("Queue After poll: "+queue);
        
        // remove 
        System.out.println("After remove: "+queue.remove());
        
        // Is Empty
        System.out.println("IS empty: "+queue.isEmpty());
        
        
        // ========= Priority Queue Example========
        System.out.println("========= Priority Queue Example========");
        
        PriorityQueue<Integer> queue2= new PriorityQueue();
        queue2.add(20);
        queue2.add(10);
        queue2.add(40);
        queue2.add(30);
        
        queue2.offer(5);
        queue2.offer(50);
        
        System.out.println("Peiority Queue: "+queue2);
        System.out.println("Peiority Queue after peak: "+queue2.peek());
        System.out.println("Peiority Queue polled: "+queue2.poll());
        System.out.println("Peiority Queue: "+queue2);
        queue2.remove(50);
        System.out.println("Peiority Queue size: "+queue2.size());
        System.out.println("Peiority Queue contains: "+queue2.contains(50));
        
        System.out.println("========= Priority Queue String Example ========");
        
        PriorityQueue<String> strq= new PriorityQueue<>();
        
        strq.add("Apple");
        strq.add("chery");
        strq.add("Banana");
        strq.add("Date");
        strq.add("3 Date");
        
        while (!strq.isEmpty()) {            
            System.out.print("----> "+strq.poll());
        }
        System.out.println("");
        PriorityQueue<Integer> strqR= new PriorityQueue<>(Collections.reverseOrder());
        
        strqR.add(20);
        strqR.add(10);
        strqR.add(40);
        strqR.add(30);
        
        System.out.println("Reverse Queue: "+strqR);
        
        
        System.out.println("Priority Queue Student");
        PriorityQueue<Student> std= new PriorityQueue<>();
        std.add(new Student("Alice", 95));
        std.add(new Student("Bob", 92));
        std.add(new Student("Parker", 75));
        std.add(new Student("Drake", 94));
        
        while (!std.isEmpty()) {            
            System.out.println(std.poll());
        }
        
        
        
        
        
    }
}
