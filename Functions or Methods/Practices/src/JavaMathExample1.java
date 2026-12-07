import java.util.*;

public class JavaMathExample1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your no X = ");
        double x = sc.nextDouble();
        System.out.print("Enter your no Y = ");
        double y = sc.nextDouble();

        // return the minimum of two numbers
        System.out.println("Minimum number of x and y is: " +Math.min(x, y));

        // return the maximum of two numbers
        System.out.println("Maximum number of x and y is: " + Math.max(x, y));

        // return the square root of y
        System.out.println("Square root of y is: " + Math.sqrt(y));

        //returns 28 power of 4 i.e. 28*28*28*28
        System.out.println("Power of x and y is: " + Math.pow(x, y));

        // It will return the Absolute value of the given value.
        System.out.println("Absolute value of the given value is: " +(int)Math.abs(x));

        // return the average of two numbers
        System.out.println("Average number of x and y is: " +avgOfTwoNo(x, y));


    }
    public static double avgOfTwoNo (double num1, double num2){
        return (num1+num2)/2;
    }
}