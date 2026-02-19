///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package Problems;
//
///**
// *
// * @author B-14
// */
// abstract class vehicle {
//     int speed;
//     double fuel;
//
//    public vehicle(int speed, double fuel) {
//        this.speed = speed;
//        this.fuel = fuel;
//    }
//     
//     
//   public abstract void start();
//   public abstract void stop();
//   
//    void displayInfo(){
//        System.out.println("Speed is "+speed+" kmph "+ " using feul "+fuel);
//   };
//}
//
// class Truck extends vehicle {
//
//    public Truck(int speed, double fuel) {
//        super(speed, fuel);
//    }
//
//    @Override
//    public void start() {
//        System.out.println("Start Truck");
//    }
//    
//     @Override
//    public void stop() {
//        System.out.println("Start");
//    }
//     void displayInfo(){
//         System.out.println("Truck info:");
//         super.displayInfo();
//   };
//}
//class Motorcycle extends vehicle {
//
//    public Motorcycle(int speed, double fuel) {
//        super(speed, fuel);
//    }
//
//    @Override
//    public void start() {
//        System.out.println("Start Motorcyle");
//    }
//     @Override
//    public void stop() {
//        System.out.println("Stop Motorcyle");
//    }
//    void displayInfo(){
//      System.out.println("Motorcycle info:");
//         super.displayInfo();
//   };
//}
//
//public class Problem1{
//    public static void main(String[] args) {
//        vehicle truck = new Truck(25, 5);
//        vehicle motor= new Motorcycle(60, 5);
//        
//        truck.displayInfo();
//        motor.displayInfo();
//    }
//}