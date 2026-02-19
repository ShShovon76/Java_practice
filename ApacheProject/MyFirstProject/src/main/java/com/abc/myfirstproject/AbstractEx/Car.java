/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.myfirstproject.AbstractEx;

/**
 *
 * @author B-14
 */
public  class Car extends Engine {

   
    @Override
    public void startEngine() {
        System.out.println("Engine Started");
    }
   
    @Override
    public void endEngine() { 
        System.out.println("Engine Stopped");
    }
    
   
    @Override
    int setGiar() {
        return 0;
    }

  
}
