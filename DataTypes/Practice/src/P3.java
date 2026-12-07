/*
    Q-3:
    Enter cost of three items from the user(using float data type)-
    a pencil, a pen, and an eraser. You have to output the total cost
    of the items back to the user as their bill.
    (Add on: You can also try adding 18% gst tax to the items  in the bill as an advanced problem)
*/

import java.util.*;

public class P3 {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        float pencil, pen, eraser;
        pencil = sc.nextFloat();
        pen = sc.nextFloat();
        eraser = sc.nextFloat();

        float Total = pencil + pen + eraser;

        System.out.println("Bill is :" +Total);

//        Add on - with 18% tax
        float newTotal = 0.18f*Total;
        System.out.println("Bill with 18% Tax: " +newTotal);

    }
}