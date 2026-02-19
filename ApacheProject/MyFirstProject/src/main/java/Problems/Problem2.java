/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

/**
 *
 * @author B-14
 */
public class Problem2 {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        Printer printer = new Printer();
        
        phone.Connect();
        phone.DiviceInfo();
        phone.Disconect();
        printer.Connect();
        printer.DiviceInfo();
        printer.Disconect();
    }
}

interface Connector{

void Connect();
void Disconect();


}

class SmartPhone implements Connector{

    @Override
    public void Connect() {
        System.out.println("Conected to smartphone..");
    }

    @Override
    public void Disconect() {
         System.out.println("Disconected to smartphone..");
    }

  
    public void DiviceInfo() {
        System.out.println("I am Smartphone");
    }

}
class Printer implements Connector{

    @Override
    public void Connect() {
         System.out.println("Conected to Printer..");
    }

    @Override
    public void Disconect() {
         System.out.println("Disconected to Printer..");
    }

  
    public void DiviceInfo() {
        System.out.println("I am a printer");
    }

}