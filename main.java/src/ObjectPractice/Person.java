
public class Person {
    public String name;// Encapsulated field
    public int age;

    public Person(String name, int age){
        this. name = name;
        this.age = age;
    }


   public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    

   public void setName(String name) {
        this.name = name;
    }


    public void setAge(int age) {

        if (age >= 20)
        this.age = age;
    }


   public void display(){
        System.out.println("Age: "+ age+ ", Name: "+ name);
    }
}
