/*
Write a java program that takes a year from the user and
print whether that year is a leap year or not.
*/

import  java.util.*;

public class P5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();

        if (year % 4 == 0){
            if (year % 100 == 0){
                if (year % 400 == 0){
                    System.out.println("is a Leap Year");
                } else {
                    System.out.println("is Not a Leap Year");
                }
            } else {
                System.out.println("is a Leap Year");
            }
        } else {
            System.out.println("is Not a Leap Year");
        }
    }
}