import java.util.*;

public class P9 {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);

        // Prompting the user to enter the number of elements in the array
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt(); // Store the array size

        // Create the array with the given size
        int [] arr = new int[n];

        // Prompting the user to enter the elements of the array
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt(); // Store each element in the array
        }

        // Calculating the sum of the array elements
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i]; // Add each element to the sum
        }

        // Print the array and the sum of its elements
        System.out.println("Array: " + Arrays.toString(arr)); // Output the array
        System.out.println("Sum of array elements: " + sum);  // Output the sum

        sc.close();  // Close the scanner to avoid resource leaks
    }
}
