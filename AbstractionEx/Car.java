/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AbstractionEx;

/**
 *
 * @author B-14
 */
public class Car implements Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Engine Started");
    }
    @Override
    public void endEngine() { 
        System.out.println("Engine Stopped");
    }
    
    @Override
    public int setGiar(int val){
        System.out.println("Giar Number "+ val);
        return val;
    }

   
}
