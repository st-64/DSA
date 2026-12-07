import java.util.*;

public class P6 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your no: ");
        int n = sc.nextInt();
        int []numbers = new int[n];
        System.out.println("Enter your numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers [i] = sc.nextInt();
        }

        reverseArrays(numbers);

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]+ " ");
        }
    }

    public static void reverseArrays (int[] numbers) {
        int left = 0, right = numbers.length-1;

        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;

            left++;
            right--;
        }
    }
}
