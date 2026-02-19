/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.ExceptionHandlingEx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author B-14
 */
public class AllextIOExample {
    public static void main(String[] args) {
//        consoleIO();

        try {
            bufferedFileIO();
        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }
    
    
    public static void consoleIO(){
        System.out.println("=== Consoel I/O === ");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
//        System.out.println();
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.println("Hello, "+name+"!");
        System.out.println("Age is, "+age);
    }
    
    // File I/O using Bufferreader and BufferedWriter
    
    public static void bufferedFileIO() throws IOException {
        System.out.println("File I/O using Bufferreader and BufferedWriter");
        
        String filePath = "C:\\Users\\B-14\\Desktop\\fileOutput\\MyFirstfile.txt";
        
        //writing 
        BufferedWriter writer = new  BufferedWriter(new FileWriter(filePath));
        writer.write("Line one using Bufferwriter");
        writer.newLine();
        writer.write("Line one using Bufferwriter");
        writer.close();
        
        //reading
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println("Read "+line);    
        }
        reader.close();
         System.out.println(); 
    }

   
}
