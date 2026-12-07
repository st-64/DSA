//Write a Java method to compute the sum of the digits in an integer.
//(Hint : Approach this question in the following way :
//a. Take a variable sum = 0
//b. Find the last digit of the number
//c. Add it to the sum
//d. Repeat a & b until the number becomes 0 )

import java.util.*;

public class P5 {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your no: ");
        int n = sc.nextInt();
        System.out.print(sumDigit(n));
    }
    public static int sumDigit(int number) {
        int sum= 0;
        while (number > 0) {
            int LD = number%10;
            sum+=LD;
            number/=10;
        }
        return sum;
    }
}
