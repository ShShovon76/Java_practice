/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.InharitanceEx;

/**
 *
 * @author B-14
 */
public class TestMain {
     public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.sound();
        d1.canEat();
        System.out.println(d1.name);
        Animal ani = new Animal();
        ani.sound();
        ani.canEat();
        System.out.println(ani.name);
        
        Tiger t1 = new Tiger();
        t1.sound();
        t1.canEat();
        
        Animal t2 = new Dog();
        t2.sound();
    }
}
