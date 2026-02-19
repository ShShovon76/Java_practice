
import java.util.Scanner;

public class Problems {
    public static void main(String[] args) {
        int [] arr ={5, 3, 8, 4, 2};
        bubbleSort(arr);
        for(int num : arr){
            System.out.print(num+" ");
        }
        // System.out.println();
        // int [] newArr= bubbleSort(arr);
        // for(int num : newArr){
        //     System.out.print(num+" ");
        // }


        // factorial

        int s = 5;
       


        // factorial(s);

        //  printFactorial(s);


        Scanner scanner = new Scanner(System.in);


        //  System.out.print("Enter your number: ");
        //     int num= scanner.nextInt();
        //      factorial(num);

        // System.out.print("Enter your name: ");
        // String name= scanner.next();
        // System.out.println("Your name is "+name);

        // System.out.print("Enter your age: ");
        // int age= scanner.nextInt();

        // System.out.println("Your Age is "+age);


       System.out.print("Enter your number: ");
            int num= scanner.nextInt();

            getPrime(num);




        scanner.close();

    }

    static  void bubbleSort(int [] arr){
        
        for (int i = 0; i < arr.length-1; i++) {
                for (int j = 0; j < arr.length-i -1; j++) {
                    if (arr[j] > arr[j+1]) {
                        int temp = arr[j];
                        arr[j]= arr[j+1];
                        arr[j+1] = temp;
                    }
                }
        }
    }

    //  static  int[] bubbleSort(int [] arr){
        
        // for (int i = 0; i < arr.length-1; i++) {
        //         for (int j = 0; j < arr.length-i -1; j++) {
        //             if (arr[j] > arr[j+1]) {
        //                 int temp = arr[j];
        //                 arr[j]= arr[j+1];
        //                 arr[j+1] = temp;
        //             }
        //         }
        // }

    //     return arr;
    // }

    

    // Factorial 


    static  int factorial(int num){
        int fact= 1;
        String val="1";
        for (int i = 2; i <= num; i++) {
            fact *= i;
            val+= "*"+i;
        }
        System.out.println("\nFactorial of "+num +": "+val+ " = "+ fact);
        return fact;
    }

    // Factorial 2 
    static void printFactorial(int num) {
        int fact = 1;
        StringBuilder expression = new StringBuilder();

        for (int i =1; i <= num; i++) {
            fact *= i;
            expression.append(i);
            if (i < num) {
                expression.append("*");
            }
        }
        expression.append(" = ").append(fact);
        System.out.println(expression);
    }


    // Prime Number

    static void  getPrime(int num){
        for (int i = 2; i < num/2; i++) {
            if (num  % i == 0 ) {
                System.out.println(num+" is not prime number");
                return;
            }
            }
            System.out.println(num+" is a prime number");
     
        }



    }



