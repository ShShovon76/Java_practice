

public class hello {
    public static void main(String[] args){

       System.out.println("Hello World");

    //    int age = 25;
    //    Integer age2 = 25;
    //    byte a = 100;
    //    Byte a1 = 100;
    //    short b = 2000;
    //    Short b1 = 2000;
    //    long c= 12345678L;
    //    Long c1 = 12345678L;
    //    float f = 3.14f;
    //    Float f1 = 3.14f;
    //    double d = 8.56;
    //    double d1 = 8.56;
    //    char grade = 'A';
    //    Character grade1 = 'A';
    //    boolean isPassed = true;
    //    Boolean isPassed1 = true;

    //    String name = "Alice";

    //    System.out.println("Name: "+ name + " "+ "Age: "+ age);


       // 3. Arithmatic operator
          System.out.println("\nArithmatic operator");
    //    double x = 10, y = 3;
    //    System.out.println("x + y = "+(x + y));
    //    System.out.println("x + y = "+(x - y));
    //    System.out.println("x + y = "+(x * y));
    //    System.out.println("x + y = "+(x / y));
    //    System.out.println("x + y = "+(x % y));


    //   // Relation (comparison) operator
            System.out.println("\nRelation (comparison) operator");
    //   System.out.println("x == y = "+(x == y));
    //    System.out.println("x != y = "+(x != y));
    //    System.out.println("x > y = "+(x > y));
    //    System.out.println("x < y = "+(x < y));
    //    System.out.println("x >= y = "+(x >= y));
    //    System.out.println("x <= y = "+(x <= y));


       //Logical operator
         System.out.println("\nLogical operator");
       boolean x= true , y = false;

       System.out.println("x && y = "+(x && y));
       System.out.println("x || y = "+(x || y));
       System.out.println("!x = "+(!x));

       // 4. Assignment operator

       int a = 5;
       a -= 1;
       a *= 2;
       a /=3;
       a %= 2;
       a = a +1;
       a = a - 1;
       System.out.println(a);

       int maxScore = 500;
       int userScore = 423;

       float percentage = (float) userScore / maxScore * 100.0f;

       System.out.println(" the percentage is "+ percentage);



       //5. Unary Operator

        System.out.println("\nUnary operator");
        int d = 5;
         System.out.println("d++ " + (++d));
         System.out.println("d++ " + (d++));
         System.out.println("d++ " + d);
         System.out.println("d++ " + (--d));
         System.out.println("d++ " + (d--));
         System.out.println("d++ " + d);
         System.out.println("!true "  + (!true));


         //6. Bitwises operator
         System.out.println("\nBitwises operator");
         int e = 5, f=  3;
         System.out.println(" e & f " + (e & f));
         System.out.println(" e | f " + (e | f));
         System.out.println(" e ^ f " + (e ^ f)); // XOR
         System.out.println(" ~e " + (~e)); // complement
         System.out.println(" e << 2 " + (e << 1));
         System.out.println(" e >> 2 " + (e >> 1));
         System.out.println(" e >>> 2 " + (e >>> 1));

         // 7 Teranry operator
         System.out.println("\nTeranry operator");
         a = 5;
        int b = 7;

         int result = (a > b ) ? 100 : 200;
         System.out.println(" Ternary result "+ result);


         // 8. instanceof operator
         System.out.println("instanceof operator");
         String str = "Hello";
         System.out.println("instanceof String " + (str instanceof String));
    }
}