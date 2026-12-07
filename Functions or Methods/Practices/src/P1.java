//Write a java method to compute the average of three number.
import java.util.*;

public class P1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the first number: ");
        double x = sc.nextDouble();
        System.out.println("Input the Second number: ");
        double y = sc.nextDouble();
        System.out.println("Input the third number: ");
        double z = sc.nextDouble();

        System.out.print(avgOfThreeNo(x, y, z));
    }
    public static double avgOfThreeNo (double num1, double num2, double num3){
        return (num1+num2+num3)/3;
    }
}