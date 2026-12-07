/*
    Write a program that reads a set of integers, and
    then prints the sum  of the even and odd integers.
*/
import java.util.Scanner;

public class P2 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int number;
        int choice;
        int sumEven = 0;
        int sumOdd = 0;

        do {
            System.out.println("Enter the number: ");
            number = sc.nextInt();
            if (number % 2 == 0) {
                sumEven += number;
            } else {
                sumOdd += number;
            }

            System.out.println("Do you want to continue? Press 1 for yes or 0 for no");
            choice = sc.nextInt();

        } while (choice == 1);
            System.out.println("Sum of even numbers: "+ sumEven);
            System.out.println("Sum of odd numbers: "+ sumOdd);
    }
}
