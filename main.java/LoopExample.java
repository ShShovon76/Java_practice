public class LoopExample {
    public static void main(String[] args) {
       // --------- For loop ---------------

       System.out.println("\n For Loop example");

       for (int i = 1; i <= 5; i++) {
           System.out.println(i);
       }

        // --------- While loop ---------------

       System.out.println("\n While Loop example");

       int j= 1;

       while (j < 5) {
           System.out.println(++j);
        
       }

       // --------- Do While loop ---------------

       System.out.println("\n Do While Loop example");

       int k= 1;
     do {
    System.out.println(k);
    k++;
     }
       while (k<= 5);


        // --------- For Each loop ---------------

       System.out.println("\n For Each Loop example");


       int [] numbers = {1,2,3,4,5};
        for (int number : numbers){
            System.out.println(number);
        }

             // --------- Break  Statement Example ---------------

       System.out.println("\n Break  in a Loop Example");

       for (int i = 1; i <= 10; i++) {
            if (i == 5){
                break;
            }

           System.out.println(i);
       }

         // --------- Continue  Statement Example ---------------

       System.out.println("\n Continue  in a Loop Example");

       for (int i = 1; i <= 10; i++) {
            if (i == 5){
                continue;
            }

           System.out.println(i);
       }


    }
}
