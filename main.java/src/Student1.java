public class Student1 {
    private String name;
    private int id;
    private char grade;

    public Student1(String name, int id, char grade) {
        this.name = name;
        this.id = id;
        this.grade = grade;
    }

    public char getGrade() {
        return  grade;
    }

    public int  getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }
    

    public static void main(String[] args) {
        Student1 a = new Student1("Shovon", 10, 'A');
        System.out.println("Id: "+a.getId()+ " Grade: "+ a.getGrade());
        a.setGrade('B');
        System.out.println("Id: "+a.getId()+ " Updated Grade: "+ a.getGrade());
    }

    
}
