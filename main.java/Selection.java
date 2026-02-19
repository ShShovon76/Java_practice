import java.util.Arrays;

public class Selection {
    public static void main(String[] args) {
        // if statement 
System.out.println("\n1. if statement");
        int x = 10, y = 3, z = 4;
        if (x > 5 && y > 5 || z < 5 && y < 5 ){
            System.out.println(" X is greater than 5");
        }

 // if else statement
    System.out.println("\n2. if  else statement");
     y = 3;
        if (y > 5){
            System.out.println(" y is greater than 5");
        }
        else {
            System.out.println(" y is not greater than 5");
        }


            // else if statement
        System.out.println("\n3. else if statement");
        z = 8;
        if ( z > 10){
             System.out.println(" z is  greater than 10");
        } 
        else if (z > 5){
             System.out.println(" z is greater than 5");
        }
        else {
             System.out.println(" z is less than or equal to 5");
        }


            //4. Switch statement

            int day= 3;
            String dayName;
            System.out.println("\n4. Example of switch statement");
            switch (day) {
                case 1:
                    dayName ="Monday";
                    break;
                    case 2:
                    dayName ="Tuesday";
                    break;
                    case 3:
                    dayName ="Wednesday";
                    break;
                    case 4:
                    dayName ="Thrustday";
                    break;

                    case 5:
                    dayName ="Friday";
                    break;
                    case 6:
                    dayName ="Saturday";
                    break;
                    case 7:
                    dayName ="Sunday";
                    break;

                default:
                    dayName = "Invalid day";

            }
             System.out.println("Day "+ day +" is "+ dayName);





            // Switch statement

             day= 5;
            String dayName2;
            System.out.println("\n4. Example of switch Expression");
            dayName2 = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thrustday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day";
        };
             System.out.println("Day "+ day +" is "+ dayName2);



             // example of switch with string


           //5. Example of Nested if statement

          int a = 15;
          int b = 20;
        System.out.println("\n5. Nested if statement");
        if (a> 10) {
            if (b > 15) {
                System.out.println(" both a and b are greater than their thresholds");
            } else {
                 System.out.println("  a is greater than 10 but b is notgreater than 15");
            }
        } else {
            System.out.println(" a is not greater than 10");
        }


        // String function

        System.out.println("\nString Function ");

        String text ="  Hello Java world  ";

        System.out.println("Length: "+ text.length());
        text = text.trim();
        System.out.println("Length: "+ text.length());

        System.out.println("Length: "+ text.trim().length());

        System.out.println("Character of index 1: "+ text.charAt(6));
        System.out.println("Substring (2 ,7): "+ text.substring(2, 7));

        String newText= " Hello java world ";
        System.out.println("Equals: "+ text.equals(newText));
        System.out.println("Equals: "+ text.trim().equalsIgnoreCase(newText.trim()));
        System.out.println("Uppercase: "+ text.toUpperCase());
        System.out.println("Lowercase: "+ text.toLowerCase());
        System.out.println("Contains: "+ text.toLowerCase().contains("JAva".toLowerCase()));
        System.out.println("Replace java to python : "+ text.toLowerCase().replace("java", "Python"));
        System.out.println("Index of o: "+ text.indexOf("o"));  
        System.out.println("LastIndex of o: "+ text.lastIndexOf("o")); 


        // split example

        String csv = "apple,banana,cherry";
        String[] fruits = csv.split(",");
        System.out.println("\nSplit csv: ");

        System.out.println(Arrays.toString(fruits));

        for (String fruit : fruits){
            System.out.println(fruit);
        }

        for (int i = 0; i < fruits.length; i++) {
            System.out.println(fruits[i]);
        }


    }

}
