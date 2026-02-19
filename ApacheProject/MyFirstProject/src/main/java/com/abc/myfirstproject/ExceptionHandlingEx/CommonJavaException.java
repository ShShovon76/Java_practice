
package com.abc.myfirstproject.ExceptionHandlingEx;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class CommonJavaException {
    
    public static void main(String[] args) {
        System.out.println("Hello!!");
//        nullPointerExample();
//        arithmaticExample();
//        ArrayIndexOutofBoundsExample();
//        ioExceptionExample();
//        numberFormationExceptionExample();
//          ClassNotFoundExceptionExample();
        try {
            //         throwHandlingExample(-5);
            throwExample2();
             ioexceptionExample(); ;
        } catch (IOException ex) {
            Logger.getLogger(CommonJavaException.class.getName()).log(Level.SEVERE, null, ex);
        }
          
        System.out.println("Bangladesh!!");
    }
    
    //1 NullPointerException
    public static void nullPointerExample(){
        try {
            System.out.println("Hello inside");
            String s = null;
            System.out.println(s.length());
            System.out.println("Bangladesh inside");
        
        } catch (NullPointerException e) {
            e.printStackTrace();
            System.out.println("NullPointerExcption "+ e.getMessage());
        } catch (Exception e) {
            System.out.println("Excption "+ e.getMessage());
        } finally{
            System.out.println("Hello I am finally!!..");
        }
         
    }
    
    //2. ArithmeticException
    public static void arithmaticExample(){
        try {
            int result = 10/0;
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
    }
    
   //3. ArrayIndexOutofBounds
    
    public static void ArrayIndexOutofBoundsExample(){
        try {
            int[] abc = {2, 3, 5};
            abc[5]=500;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index out of Bounds "+e.getMessage());
        }
    }
    
    //4. IOException
    public static void ioExceptionExample(){
        try {
            FileReader reader = new FileReader("C:\\Users\\B-14\\Desktop\\File_exam\\stars-13910.gif");
        } catch (IOException e) {
            System.out.println("caught IoException: "+e.getMessage());
        }
    }
    
    //5 NumberFormationException
     public static void numberFormationExceptionExample(){
        try {
            String d= "abc";
           int num = Integer.parseInt(d);
        } catch (NumberFormatException e) {
            System.out.println("caught NumberFormatException: "+e.getMessage());
        }
    }
     //6 ClassNotFoundException
     public static void ClassNotFoundExceptionExample(){
        try {
           Class.forName("com.fake.ClassName");
        } catch(ClassNotFoundException e) {
            System.out.println("caught ClassNotFoundException: "+e.getMessage());
        }
    }
     
     
     // ThrowKeyword
     public static void throwExample(int age){
         if(age < 0 ){
         throw new ArithmeticException("Age Must be 0+");
         }else{
         System.out.println("Welcome!!");
         }
     }
      public static void throwHandlingExample(int age){
          try { 
              throwExample(age);
          } catch (ArithmeticException e) {
              System.out.println(e.getMessage());
          }
      }
     
      
      // throws Keyword
      
       public static void throwExample2()throws java.io.IOException{
           throw new java.io.IOException("file not found.");
       }
       public static void ioexceptionExample()throws java.io.IOException {
        FileReader reader = new FileReader("C:\\Users\\B-14\\Desktop\\File_exam\\stars-13910.gif");
       }
      
}
