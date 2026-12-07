import java.util.*;

public class LFC {
    public static void main(String[] args) {
/*
       Loops(Flow Control):-
       while Loop
       for Loop
       do while Loop
*/

/*
        while Loop:
        int counter = 0;
        while (counter < 10){
            System.out.println("Hello World!");
            counter++;
        }
        System.out.println("printer HW 10x");
*/

/*
        Print numbers from 1 to n :-
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number: ");
        int n = sc.nextInt();
        int counter = 1;
        while (counter <= n) {
            System.out.print(counter+" ");
            counter++;
        }
*/

/*
    Print sum of first n natural numbers:
    Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;
        while (i<=n){
            sum += i;
            i++;
        }
        System.out.println("Sum is: "+sum);

        int lines = 1;
        while (lines<=4){
            System.out.println("****");
            lines++;
        }
*/

/*
        for Loop:
        for (int i=1; i<=4; i++){
            System.out.println("****");
        }
*/

/*
        Print Reverse of a number:
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        while (n>0) {
            int LastDigit = n % 10;
            System.out.print(LastDigit+" ");
            n/=10;
        }
*/

/*
        Reverse the given number:-
        int n = 10899;
        int rev = 0;
        while (n > 0) {
            int LastDigit = n % 10;
            rev = (rev * 10) + LastDigit;
            n/=10;
        }
        System.out.println(rev);
*/

/*
        Break Statements:
        for (int i=1; i<=5; i++){
            if (i == 3) {
                break;
            }
            System.out.println(i);
        }
        System.out.println("i am exit the loop");
*/

/*
        Keep entering numbers till user enters a multiple of 10:
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Enter your number: ");
            int n = sc.nextInt();
            if (n % 10 == 0){
                break;
            }
            System.out.println(n);
        }while (true);
*/

/*
        Continue Statement:
            for (int i=1; i<=5; i++){
            if (i == 3){
                continue;
            }
            System.out.println(i);
        }
*/

/*
        Display all numbers entered by user expect multiples of 10:
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Enter your number: ");
            int n = sc.nextInt();
            if (n % 10 == 0){
                continue;
            }
            System.out.println("number was: "+n);
        }while (true);
*/

/*
        Check if a number is prime or not:
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        if (n == 2){
            System.out.println("n is a prime number");
        } else {
            boolean isPrime = true;
            for (int i=2; i<=Math.sqrt(n); i++){
                if (n % i == 0){
                    isPrime = false;
                }
            }
            if (isPrime == true){
                System.out.println("n is a prime number");
            } else {
                System.out.println("n is not a prime number");
            }
        }
*/

    }
}