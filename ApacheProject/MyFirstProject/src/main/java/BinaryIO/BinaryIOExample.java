/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BinaryIO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 *
 * @author B-14
 */
public class BinaryIOExample {

    public static void main(String[] args)  throws IOException {
        FileInputStream in = null;
        FileOutputStream out = null;
        try {
            in = new FileInputStream("C:\\Users\\B-14\\Desktop\\Shovon\\oldImage\\newVideo.mp4");
            out = new FileOutputStream("C:\\Users\\B-14\\Desktop\\Shovon\\copyIamge\\newVideo.mp4");
            int c;
            while ((c = in.read()) != -1) {
                System.out.println(c + " " + (char) c);
                out.write(c);
            }  
        
        } catch (IOException e) {
                e.printStackTrace();
        }
         finally {
            if (in != null) {
                in.close();
            }
            if (out != null) {
                out.close();
            }

        }
    }
}
