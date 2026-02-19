package BinaryIO;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.logging.Level;
import java.util.logging.Logger;

public class copyImage {

    public static void main(String[] args) {
//        nio();
//    writeObject();
       radObject();
    }

    public static void nio() {
        Path source = Paths.get("C:\\Users\\B-14\\Desktop\\Shovon\\oldImage\\newVideo.mp4");
        Path dest = Paths.get("C:\\Users\\B-14\\Desktop\\Shovon\\copyIamge\\newVideo3.mp4");

        try {
            // Copy file
            Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.err.println("Error copying file: " + e.getMessage());
        }
    }

   //=========== Object Serialization =============

    private static void writeObject() {
        String Object_file = "C:\\Users\\B-14\\Desktop\\Shovon\\oldImage\\text.abc";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(Object_file))) {
            for (int i = 0; i < 10; i++) {
                oos.writeObject(new Student(i+1, "Rasel"+i, "java"+i));

            }
            System.out.println("Object written to " + Object_file);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
    private static void radObject() {
         String Object_file = "C:\\Users\\B-14\\Desktop\\Shovon\\oldImage\\text.abc";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(Object_file))) {
            while (true) {                
                Student st = (Student) ois.readObject();
                System.out.println("Object read "+ st.getName());
            }

            } catch (EOFException ex) {
            System.out.println("All objects read form file,");
        } catch (IOException | ClassNotFoundException e ){
            e.printStackTrace();
        }
           
        } 

 }
 

 class  Student implements Serializable {

        private int id;
        private String name;
        private String course;

        public Student(int id, String name, String course) {
            this.id = id;
            this.name = name;
            this.course = course;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCourse() {
            return course;
        }

        public void setCourse(String course) {
            this.course = course;
        }

    }