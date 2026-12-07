//import java.util.*;

public class FM {

/*
    public static void printHW () {
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.print("Hello World");
    }
*/

/*
    Syntax With Parameters
    public static int calculateSum (int num1, int num2) { // formal parameters or parameters
        int sum = num1 + num2;
        return sum;
    }
*/

    public static void swap (int a, int b) {
        //swap
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a =" +a);
        System.out.println("b =" +b);
    }

    public static int product (int num1, int num2) {
        return num1 * num2;
    }

    public static int factorial (int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static int BC (int n, int r) {
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int nmr_fact = factorial(n-r);
        return fact_n/(fact_r*nmr_fact);
    }

    //Function Overloading
    public static int sum (int a, int b){
        return a+b;
    }
    public static int sum (int a, int b, int c){
        return a+b+c;
    }
    public static float sum (float a, float b){
        return a+b;
    }

//    Check if number is prime or not
//    Only for n>=2
    public static boolean isPrime (int n) {
////        boolean isPrime = true;
////        Corner Case
////        2
////        if (n == 2) {
////            return true;
////        }
////        for (int i = 2; i<=n-1; i++) {
////            if (n % i == 0) {
////                    return false;
////            }
////        }
////        return  true;

//        Optimized Method
        if (n == 2) {
            return true;
        }
        for (int i = 2; i<=Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return  true;

    }

    public static void primesInRange (int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    //Binary to Decimal conversion
    public static void binToDec (int binNum ) {
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;

        while (binNum > 0) {
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int) Math.pow(2, pow));

            pow++;
            binNum = binNum / 10;
        }
        System.out.println("Decimal of " + myNum + " = " + decNum);
    }

    //Decimal to Binary conversion
    public static void decToBin (int decNum ) {
        int myNum = decNum;
        int pow = 0;
        int binNum = 0;

        while ( decNum > 0) {
            int lastDigit = decNum % 2;
            binNum = binNum + (lastDigit * (int) Math.pow(10, pow));

            pow++;
            decNum = decNum / 2;
        }
        System.out.println("binary of " + myNum + " = " + binNum);
    }


    public static void main (String[] args) {

/*
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = calculateSum(a, b); // arguments or actual parameters
        System.out.println(sum);
*/

/*
        Swap - Value exchange
        int a = 5;
        int b = 10;
        swap(a, b);
*/

/*
        Product of a and b
        int a = 3;
        int b = 4;
        System.out.println("a*b = " + product(a, b));
        System.out.println("a*b = " + product(10, 5));
*/

        // factorial
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        System.out.println(factorial(a));

        //Binomial Coefficient
//        System.out.println(BC(5, 2));

        //Function Overloading
//        System.out.println(sum(1, 2, 3));
//        System.out.println(sum(2, 5));
//        System.out.println(sum(2f, 2.5f));

//      Check if number is prime or not
//        primesInRange(20);

//        Binary to Decimal conversion
//        binToDec(101);
//        Decimal to Binary conversion
       decToBin(5);

//        Method Scope
//        System.out.println(s); Code here cannot use
//        int s = 45;
//        System.out.println(s); // Code here can use

//        Block Scope
//        int p = 20;
//        {
//            int s = 45;
//            System.out.println(p);
//        }
//        System.out.println(s); // error

    }
}