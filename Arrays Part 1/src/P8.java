import java.util.Scanner;
public class P8 {
    public static boolean isPalindrome(int [] num) {
        int left = 0;  // Pointer to start of array
        int right = num.length-1;  // Pointer to end of array

        // Compare numbers symmetrically
        while (left < right) {
            if (num[left] != num[right]) {
                System.out.println("this is not a palindrome");
                return false;  // If numbers don't match, it's not a palindrome
            }
            left++;
            right--;
        }

        System.out.println("this is a palindrome");
        return true;  // The number is a palindrome
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your size of no: ");
        int n = sc.nextInt();
        System.out.println("Enter your numbers: ");
        int []num =  new int[n];
        for (int i = 0; i < num.length; i++) {
            num[i] = sc.nextInt();
        }
        System.out.println(isPalindrome(num));
    }
}
