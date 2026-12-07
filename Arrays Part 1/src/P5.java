import java.util.*;
public class P5 {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your no: ");
        int n = sc.nextInt();
        int []numbers = new int[n];

        System.out.print("Enter your numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }

        getLargest(numbers);

    }
    public static void getLargest (int[] numbers) {
        int largest = Integer.MIN_VALUE; // -infinity
        int smallest = Integer.MAX_VALUE; // +infinity

        for (int i = 0; i < numbers.length; i++) {
            if (largest < numbers[i]) {
                largest = numbers[i];
            }

            if (smallest > numbers[i]) {
                smallest = numbers[i];
            }
        }
        System.out.println("Largest value is : " + largest);
        System.out.println("Smallest value is : " + smallest);
    }
}
