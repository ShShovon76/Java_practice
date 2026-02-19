/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.CollectionsExample;

/**
 *
 * @author B-14
 */
public class Student implements Comparable<Student> {
    public String name;
    public int grade;
    
    public Student( String name,  int grade){
        this.name= name;
        this.grade= grade;
    }

    @Override
    public int compareTo(Student o) {
       return   this.grade - o.grade;
     }
    
    @Override
    public String toString() {
        return name + " : " + grade;
    }
}


