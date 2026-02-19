/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProblemSolve;

/**
 *
 * @author B-14
 */
 class Truck extends Vehicle {

    int weight;

    Truck(double regularprice, String color, int weight) {
        super(regularprice, color);
        this.weight = weight;

    }

    @Override
    public double getPurchagePrice() {

        if (weight > 2000) 
            return regularprice * 0.9;
         else 
            return regularprice;
        
    }
}
