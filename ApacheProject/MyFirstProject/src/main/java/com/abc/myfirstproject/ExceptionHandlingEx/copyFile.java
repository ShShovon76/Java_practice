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
import java.io.*;


/**
 *
 * @author B-14
 */
public class copyFile {
    public static void main(String[] args) {
         try {
            bufferFileReadWrite();
        } catch (IOException e) {
            System.out.println("Something went wrong!");
            e.printStackTrace();
        }
    }


public static void bufferFileReadWrite() throws IOException{
    System.out.println("File I/O using Bufferreader and BufferedWriter");
    
    
        
        String oldfilePath = "C:\\Users\\B-14\\Desktop\\fileOutput\\MyFirstfile.txt";
        String newfilePath = "C:\\Users\\B-14\\Desktop\\fileInput\\abc\\MyFirstfile1.txt";
        
        File newFile= new  File(newfilePath);
        File parentDir = newFile.getParentFile();
        
        if (!parentDir.exists()){
        parentDir.mkdirs();
        }
         
        //reading
        BufferedReader reader = new BufferedReader(new FileReader(oldfilePath));
        //writing 
        BufferedWriter writer = new  BufferedWriter(new FileWriter(newfilePath)); 
        String line;
        while ((line = reader.readLine()) != null) {
            writer.write(line);
            writer.newLine();
            
        }
        
        writer.close();
        reader.close();
         System.out.println(); 
    }

}




