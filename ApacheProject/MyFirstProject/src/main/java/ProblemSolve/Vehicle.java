/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProblemSolve;

/**
 *
 * @author B-14
 */
 class Vehicle {

    double regularprice;
    String color;

    public Vehicle(double regularprice, String color) {
        this.regularprice = regularprice;
        this.color = color;
    }

    double getPurchagePrice() {
        return regularprice;
    }
}
