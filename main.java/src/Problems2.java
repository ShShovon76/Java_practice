

public class Problems2 {
    public static void main(String[] args) {
        
       int [] arr ={5, 3, 8, 4, 2};
        bubbleSort(arr);
          System.out.println("\n Sum= "+add(arr));

    }

    static  void bubbleSort(int... arr){
         StringBuilder result = new StringBuilder();
        for (int i = 0; i < arr.length-1; i++) {
                for (int j = 0; j < arr.length-i -1; j++) {
                    if (arr[j] > arr[j+1]) {
                        int temp = arr[j];
                        arr[j]= arr[j+1];
                        arr[j+1] = temp;
                    }
                }
        }
         for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
           
        }
        System.out.println();
    }

    static int add(int... numbers ){
           int sum = 0;
            for (int i = 0; i < numbers.length; i++) {
                sum += numbers[i];
            }
            return sum;
        }
}

