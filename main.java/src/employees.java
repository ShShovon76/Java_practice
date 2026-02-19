
public class employees {

    public Long id;
    public String name;
    public String designation;
    public double salary;

    public employees(){

    }

    public employees(Long id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    public double getSalary() {
        if (designation == "MD") {
            return salary * 1.5;
        } else if (designation == "DEV") {
            return salary * 1.2;
        } else if (designation == "MAN") {
            return salary * 1.1;
        } else if (designation == "DES") {
            return salary * 1.3;
        } else if (designation == "HR") {
            return salary * 1.4;
        } else {
            return salary;
        }
    }

    public static double calculate(double salary, double percent) {
        return salary * percent / 100;
    }

    public static void main(String[] args) {

    }

}
