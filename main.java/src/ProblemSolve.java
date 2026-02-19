
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;

public class ProblemSolve {
    public static void main(String[] args) {

        // 1. Sum 
        Integer[] newArr= {1, 2, 3, 4, 5};

        

        Integer sum=0;

        for (int x : newArr) {
            sum+=x;
        }
        System.out.println("1. Sum1 "+sum);

        // 2. Largest
        Integer[] newArr2 = {10, 20,30, 5, 15};
        Arrays.sort(newArr2);

        int largest = newArr2[newArr2.length-1];

        System.out.println("2. The largest is " +largest);

         // 3. Smallest

         Integer[] newArr3 = {10, 20,30, 5, 15};
        Arrays.sort(newArr3);

        int smallest = newArr3[0];

        System.out.println("3. The Smallest is " +smallest);

        // 4. Even odd

         Integer[] newArr4 = {10, 20,30, 5, 15};
         int evenCount=0;

         for (int e : newArr4) {
             if (e % 2 == 0) {
                 evenCount++;
                 
             }
          
         }
          System.out.println("Number of even Number is: "+ evenCount);

         for (int i = 0; i < newArr4.length; i++) {
             if (newArr4[i]%2 ==0){
                System.out.println("The even is "+newArr4[i]);
             }
         }

        Integer[] newArr5 = {1, 2, 3, 4, 5} ;
         Arrays.sort(newArr5, Collections.reverseOrder());
         System.out.println("The sorted Array is "+ Arrays.toString(newArr5));


       












    }
}
