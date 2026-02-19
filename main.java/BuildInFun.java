
import java.util.Random;

public class BuildInFun {
    public static void main(String[] args) {
        // Mathematical Funtion

        System.out.println("Mathmetical Functions");
        System.out.println("Absolute value of -5: "+ Math.abs(-5));
        System.out.println("Max of 10 and 20: "+ Math.max(10, 20));
        System.out.println("Min of 10 and 20: "+ Math.min(10, 20));
        System.out.println("Square of 20: "+ Math.sqrt(20));
        System.out.println("2 Raised to Power 3: "+ Math.pow(2, 3));
        System.out.println("Round 4.6: "+ Math.round(4.6));
        System.out.println("Floor 4.9: "+ Math.floor(4.9));
        System.out.println("Ceil 4.1: "+ Math.ceil(4.1));

        // Random value
        double randomValue = (int)(Math.random()*101);
        System.out.println("Random Value " + randomValue);
         randomValue = Math.random();
        System.out.println("Random Value " + randomValue);

        // double randomValue = Math.random();

        for (int i = 0; i < 10; i++){
                System.out.println("Random Value "+ (i+1)+ " : "+ (int)(Math.random()*100 +1));
        }


        //Generating Random number by using random class

        Random rand = new Random();
         for (int i = 0; i < 10; i++){
                System.out.println("Random Value "+ (i+1)+ " : "+ (rand.nextInt(101)));
        }


        // 

        double degrees = 90;
        double redians = Math.toRadians(degrees);
        System.out.println("Sin(90º): " + Math.sin(redians));
        System.out.println("Cos(90º): " + Math.cos(redians));
        System.out.println("tan(90º): " + Math.tan(Math.toRadians(45)));


        // Charater Functions

        System.out.println("\nCharacter functions");
        char ch= 'a';
        System.out.println("Is 'a' a letter? "+ Character.isLetter(ch));
        System.out.println("Is '9' a Digit? "+ Character.isDigit('9'));
        System.out.println("Is space a whitespace? "+ Character.isWhitespace(' '));
        System.out.println("Is 'A'  Uppercase? "+ Character.isUpperCase('A'));
        System.out.println("Is 'a'  lowercase? "+ Character.isLowerCase('a'));
        System.out.println("Uppercase of b "+ Character.toUpperCase('b'));
        System.out.println("lowercase of b "+ Character.toLowerCase('B'));
        
        System.out.println();










    }


}
