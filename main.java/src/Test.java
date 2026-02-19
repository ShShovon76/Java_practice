import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        employees emp1= new employees();

        emp1.id= 50l;
        emp1.name= "Shovon";
        emp1.salary= 10000;
        emp1.designation= "HR";


        employees emp2 = new employees(60l, "Mamun", "MAN", 50000);

       double emp1Salary= emp1.getSalary();
       double emp2Salary = emp2.getSalary();

       System.out.println("EMP1= "+emp1Salary+"  EMP2="+emp2Salary);
       System.out.println("EMP1= "+emp1.getSalary()+"  EMP2= "+emp2.getSalary());

       double emp1Tax= employees.calculate(emp1Salary, 10);
       double emp2Tax= employees.calculate(emp2Salary, 20);
       System.out.println("EMP1Tax= "+emp1Tax+"  EMP2Tax="+emp2Tax);


    int []arr = {5,7,2,3,9,4,5,6};
        // int sm= getSecondL(arr);
        // System.out.println("The Second smallest is= "+sm);

        Test t1= new Test();
        int result = t1.getSecondL(arr);
        System.out.println("The Second smallest is= "+result);



        int[] arr2= {1,2,3,4,5};
        System.out.println("IsShorted = "+isSorted(arr2));
       

        
        Test t= new Test();
        t.greetings("shovon");

        t.greetings();

        
    }

        // Shorted Aray
    // public static boolean isSorted(int []arr){
    //    int[] copyArr = Arrays.copyOf(arr, arr.length);
    //    Arrays.sort(copyArr);
    //    return Arrays.equals(arr, copyArr);
    // }

     public static boolean isSorted(int []arr){
       for (int i = 0; i < arr.length-1; i++) {
        if (arr[i] > arr[i+1]) {
            return false;
        }
       }
       return true;
    }

    // Geting second Largest
    public  int getSecondL (int[]array){
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < array.length; i++) {
            if(array[i]>max){
                secondMax= max;
                max= array[i];
            }else if (array[i]> secondMax && array[i]!=max) {
                secondMax= array[i];
            }
        }

        if (secondMax != Integer.MIN_VALUE) {
            return secondMax;
            
        }
        return 0;
    }


    // greetings

    public void greetings(String name){
        System.out.println("Hello!!"+name);
       
    }
     public  void greetings(){
        System.out.println("Hello!!");
       
    }

    static int [] removeDuplicates(int[]arr){
        return  Arrays.stream(arr).distinct().toArray();
    }

    static int findMissing(int[] arr, int n) {
        int expectedSum = n * (n + 1) / 2;
        int actualSum = Arrays.stream(arr).sum();
        return expectedSum - actualSum;
    }

}
