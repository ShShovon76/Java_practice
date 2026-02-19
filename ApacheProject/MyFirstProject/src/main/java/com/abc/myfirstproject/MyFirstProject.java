/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.abc.myfirstproject;

import com.abc.myfirstproject.entity.Dog;
import com.abc.myfirstproject.entity.Student;
import java.util.Arrays;

/**
 *
 * @author B-14
 */
public class MyFirstProject {

    public static void main(String[] args) {
//        System.out.println("Hello World!");
//        
//    Student st1= new Student(8, "Khalid", 30);
//        
////        st1.setName("Muhammad");
////       st1.printAll();
////        System.out.println(st1.getAll());
////        System.out.println(st1.getName());
////        System.out.println(st1.getAge());
//        
//        Student [] stu = new Student[10];
//        stu[0] = new Student(1, "Alice", 20);
//        stu[1] = new Student(2, "Bob", 21);
//        stu[2] = new Student(3, "Charlie", 22);
//        stu[3] = new Student(4, "Diana", 20);
//        stu[4] = new Student(5, "Ethan", 23);
//        stu[5] = new Student(6, "Fiona", 21);
//        stu[6] = new Student(7, "George", 22);
//        stu[7] = st1;
//        
//        
//        System.out.println();
//    
//        for (int i = 0; i < stu.length; i++) {
//            System.out.println(stu[i]);
//        }
//        
//        for (Student x : stu) {
//           if (x != null)
//           { x.printAll();}
//        }
        

        Dog d = new Dog("Tommy", "Dhaka");
        printDog(d);
    }
    
    public static void printDog(Dog a){
        System.out.println("Dog name: " + a.name);
         System.out.println("Dog Address: " + a.address);
   }
   
}
