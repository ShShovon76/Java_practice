
package Problems;


public class Problem3 {

    public static void main(String[] args) {
        
        Truck r1 = new Truck(5000.0, "red", 3000);
        Truck r2 = new Truck(5000.0, "red", 2000);
        
        System.out.println(r1.getPurchasePrice());
        System.out.println(r2.getPurchasePrice());
        
    }
}

abstract class Vehicle {

    double regularPrice;
    String color;

    public Vehicle(double regularPrice, String color) {
        this.regularPrice = regularPrice;
        this.color = color;
    }

    abstract double getPurchasePrice();

}

class Truck extends Vehicle {

    int weight;

    public Truck(double regularPrice, String color, int weight) {
        super(regularPrice, color);
        this.weight = weight;
    }

    @Override
    double getPurchasePrice() {
        
        if (weight > 2000) {
            return regularPrice * 0.9;
        }
        else{
        return regularPrice;
        }
    }

}
