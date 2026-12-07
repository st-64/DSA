import java.util.*;

public class JavaBasics {
    public static void main (String[]args){
//        Output in Java
//        System.out.println("Hello World!");
//        System.out.print("Hello World! \n");
//        System.out.print("Hello World!");

//        Print a Pattern
//        System.out.println("****");
//        System.out.println("***");
//        System.out.println("**");
//        System.out.print("*");

//        Variables in Java
//        int a =10;
//        int b = 5;
//        int sum = 2*(a+b);
//        System.out.println(sum);
//        String name = "Tony Stark";
//        System.out.println(name);
//
//        a = 50;
//        System.out.print(a);

//        Data types in java
/*
        there are two types :- Primitive and Non-Primitive byte - 1 byte
          short    String
          char     Array
          boolean  Class
          int      Object
          long     Interface
          float
          double
*/
//        byte b = 8;
//        System.out.println(b);
//        char ch = 'a';
//        System.out.println(ch);
//        boolean var = false;
//        System.out.println(var);
//        float price = 10.5F;
//        System.out.println(price);
//        int number = 25;
//        System.out.println(number);
        //long
        //double
//        short s = 240;
//        System.out.println(s);

/*      size of data types (bytes(8 bits)) :-
          byte - 1 byte
          short - 2 bytes
          char - 2 bytes
          boolean - 1 byte
          int - 4 bytes
          long - 8 bytes
          float - 4 bytes
          double - 8 bytes

*/
//        Sum of a and b :-
//        int a = 10;
//        int b = 5;
//        int sum = a+b;
//        System.out.println(sum);

//        Hi there! is a single line comment
/*
        this is a
           multi-line
        comment
*/
/*
        Input in Java :-
        next
        nextLine
        nextInt
        nextByte
        nextFloat
        nextDouble
        nextBoolean
        nextShort
        nextLong
*/
        Scanner sc = new Scanner(System.in);
//        String input = sc.next();
//        System.out.println(input);
//        String name = sc.nextLine();
//        System.out.println(name);
//        int num = sc.nextInt();
//        System.out.println(num);

//        Sum Of a and b :-
//        System.out.println("Enter Your First no :- ");
//        int a = sc.nextInt();
//        System.out.println("Enter Your Second no :- ");
//        int b = sc.nextInt();
//        int sum = a+b;
//        System.out.println("Sum of a and b : " +sum);

//       Product of a and b :-
//        System.out.println("Product of a :- ");
//        int a = sc.nextInt();
//        System.out.println("Product of b :- ");
//        int b = sc.nextInt();
//        int product = a*b;
//        System.out.println("Product of a and b : " +product);

//        Area of the circle :-
//        float rad = sc.nextFloat();
//        float area = 3.14f*rad*rad;
//        System.out.println(area);

//        Type Conversion/Widening Conversion/Implicit Conversion :-
//        float num = sc.nextInt();
//        System.out.println(num);

//        Type Casting :-
//        float a = 25.0f;
//        int b = (int) a;
//        System.out.println(b);

//        char ch = 'a';
//        char ch2 = 'b';
//        int number = ch;
//        int number2 = ch2;
//        System.out.println(number);
//        System.out.println(number2);

//        Type Promotion in Expression :-
//        char a = 'a';
//        char b = 'b';
//        System.out.println((int) (a));
//        System.out.println((int) (b));
//        System.out.println(a);
//        System.out.println(b-a);

//        short a =5;
//        byte b = 25;
//        char c = 'c';
//        System.out.println((int)c);
//        byte bt = (byte) (a+b+c);
//        System.out.println(bt);

        int a = 10;
//        float b = 20.25f;
        long c = 250;
        short d = 25;
//        float ans = a+b+c+d;
//        double d = 30;
//        double ans = a+b+c+d;
//        System.out.println(ans);
        System.out.println(a+c+d);

    }
}
//Boilerplate code