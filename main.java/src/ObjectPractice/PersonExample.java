public class PersonExample {
    public static void main(String[] args) {
        Person person = new Person("shovon", 25);
        Person person2 = new Person("shakil", 25);
        Person person3= new Person("Rahim" , 23);

        person.setName("Mamun");
        person2.setAge(35);

        person3.display();
        person.display();
        person2.display();

        System.out.println(person.getName());
        System.out.println(person2.getName());

    }
}