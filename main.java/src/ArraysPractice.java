public class ArraysPractice {
    public static void main(String[] args) {
        // Array Ages

        int [] ages = {20, 22, 18, 35, 48, 26, 87, 70};

        float avg, sum = 0;

        // Get the length of the array

        int length = ages.length;
        // Loop through the elements of the array

        for ( int age : ages) {
            sum+= age;
        }
        System.out.println(sum);

        // Calculate the average by dividing the sum by the length

        avg = sum/length;
        System.out.println("The average age is: " + avg);

        // Create a 'lowest age' variable and assign the first array element of ages to it
        int lowestAge = ages[0];

       // Loop through the elements of the ages array to find the lowest age
        for (int age : ages) {
        // Check if the current age is smaller than the current 'lowest age'
        if (lowestAge > age) {
            // If the smaller age is found, update 'lowest age' with that element
            lowestAge = age;
        }
        }

        // Output the value of the lowest age
        System.out.println("The lowest age in the array is: " + lowestAge);


         int highestAge = ages[0];
        for (int age : ages) {
        
        if ( age > highestAge) {
            // If the smaller age is found, update 'lowest age' with that element
           highestAge = age;
        }
        }
        System.out.println("The Higest age in the array is: " + highestAge);

    }
}
