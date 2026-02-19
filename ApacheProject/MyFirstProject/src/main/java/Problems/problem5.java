/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 *
 * @author B-14
 */
public class problem5 {
    public static void main(String[] args) {
//        filereadWrite();
            nioExample();
    }
    public static void filereadWrite() {
        String source = "C:\\Users\\B-14\\Desktop\\fileInput\\MyFirstfile1.txt";
        String dest = "C:\\Users\\B-14\\Desktop\\fileOutput\\MyFirstfile4.txt";
        
        File sourcefile= new File(source);
        File destfile= new File(dest);
        
        if (!sourcefile.exists()) {
            System.out.println("Source file not exits");
            return;
        }
        try (
                BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourcefile));
                BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destfile, true));
                ) {
            byte [] buffer= new byte[4096];
            int readBytes;
            while ((readBytes= bis.read(buffer)) != -1) {                
                bos.write(buffer, 0, readBytes);
            }
            System.out.println("File copied successfully ");
        } catch (IOException e) {
            e.printStackTrace();
        }
         
    }
    
    public static void nioExample() {
        
        Path source = Paths.get("C:\\Users\\B-14\\Desktop\\fileInput\\MyFirstfile1.txt");
        Path dest = Paths.get("C:\\Users\\B-14\\Desktop\\fileOutput\\MyFirstfile3.txt");
        
        try {
            Path destDir= dest.getParent();
            if (!Files.exists(destDir)) {
                Files.createDirectories(destDir);
            }
            Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Copied Successfully");
        } catch (Exception e) {
            System.out.println("Exception "+ e.getMessage());
        }
    }
}
