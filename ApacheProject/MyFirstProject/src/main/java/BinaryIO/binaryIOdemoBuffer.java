/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BinaryIO;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 *
 * @author B-14
 */
public class binaryIOdemoBuffer {
    public static void main(String[] args) {
        copyImage();
    }
    
    private static void copyImage(){
    String source= "C:\\Users\\B-14\\Desktop\\Shovon\\oldImage\\newVideo.mp4";
    String dest = "C:\\Users\\B-14\\Desktop\\Shovon\\copyIamge\\newVideo2.mp4";
        try ( BufferedInputStream bis= new BufferedInputStream(new FileInputStream(source));
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest));){
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            
            while ((bytesRead = bis.read(buffer)) != -1) {                
                bos.write(buffer, 0, bytesRead);
            }
            
             if (bis != null) {
                bis.close();
            }
            if (bos != null) {
                bos.close();
            }
        } catch (IOException e) {
            e.printStackTrace();    
        }
    
        System.out.println("File copied successfully ");
    }
}

