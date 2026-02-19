/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.CollectionsExample;

import java.util.Stack;

/**
 *
 * @author B-14
 */
public class StackExample {
    public static void main(String[] args) {
        // ======= STACK EXAMPLE =====
        
        System.out.println("===== Stack Example====");
        Stack<String> stack = new Stack<>();
        
        // Add elements
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push("D");
        stack.push("E");
        System.out.println("Stack after push: "+stack);
        
//        peek at the top / last element
        System.out.println("Top Element (Peek): "+stack.peek());
        
        // pop element
        System.out.println("Top Element (Pop): "+stack.pop());
        System.out.println("Top Element (Peek): "+stack.peek());
        
        // Stack Search
        System.out.println("Position of B from top: "+  stack.search("B"));
        
        //Empty
        System.out.println("Is empty?: "+  stack.empty());
        
        
    }
}
