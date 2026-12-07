/* Question 1 :
    In a program , input 3 numbers: A, B, and C.
    You have to output the average of these 3 numbers.
*/

import java.util.*;

public class P1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int a, b, c;
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        float avg = (a+b+c)/3f;
        System.out.println("avg is : "+avg);

    }
}