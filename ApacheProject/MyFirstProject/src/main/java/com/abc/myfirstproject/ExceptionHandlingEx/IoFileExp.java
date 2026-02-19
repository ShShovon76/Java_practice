/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.ExceptionHandlingEx;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;


public class IoFileExp {
    public static void main(String[] args) {
        try {
            
            bufferedFileIO2();
           
         System.out.println("Successfully wrote to the file.");
            
        } catch (Exception e) {
            System.out.println("Something went wrong!!");
        }
    }
    
    
    
    public static void bufferedFileIO2() throws IOException{
    
    String filePath = "C:\\Users\\B-14\\Desktop\\fileOutput\\MyFirstfile.txt";
    
    FileWriter writer = new FileWriter(filePath);
    writer.write("Line one using Bufferwriter\n");
    writer.write("Line one using Bufferwriter  abc");
    writer.close();
   
   
    }
    
}


