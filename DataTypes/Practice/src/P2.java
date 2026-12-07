/*
    In a Program, input the side of a square .You have to output the area of the square.
    (Hint : area of a square is (side*side))
*/


import java.util.Scanner;

public class P2 {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Side of square is : ");
        int side = sc.nextInt();
        System.out.println("area of square is : ");
        int area = side*side;
        System.out.println(area);
    }
}