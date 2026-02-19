/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

/**
 *
 * @author B-14
 */
public class Problem4 {
    public static void main(String[] args) {
        Manager man= new Manager("Shovon", 50000, 50);
        Developer dev = new Developer("Mamun", 45000, "Java");
        
        man.displayDetails();
        dev.displayDetails();
    }
}

class Employee{
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public void displayDetails(){
         System.out.println("Name: "+ name+ " Salary: "+ salary);
    }
}

class Manager extends Employee{
    int teamSize;
    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    @Override
    public void displayDetails() {
       System.out.println("Name: "+ name+ " Salary = "+ salary+" Team Size = "+ teamSize);
    }
    
}
class Developer extends Employee{
   String programingLanguage;
    public Developer(String name, double salary, String programingLanguage) {
        super(name, salary);
        this.programingLanguage = programingLanguage;
    }

    @Override
    public void displayDetails() {
        System.out.println("Name: "+ name+ " Salary = "+ salary+" Programing Language = "+ programingLanguage);
    }
    
}