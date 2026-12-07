import java.util.*;

public class CS {
    public static void main(String[] args) {
/*
    Conditional Statement :-
    if, else
    else if
    ternary operator
    switch
*/

/*
        if, else:-

        int age = 16;

        if (age >= 18){
            System.out.println("Adult: Vote, Drive");
        }

        if (age > 13 && age < 18) {
            System.out.println("Teenager");
        }
        else {
            System.out.println("not adult");
        }
*/

/*
  Print the largest of 2 :-
        int a = 4, b = 3;

        if (a >= b) {
            System.out.println("A is largest of 2");
        } else {
            System.out.println("B is largest of 2");
        }
*/

/*
        Print if a number is Odd or Even :-

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
*/

/*
        else if:-
        int age = 16;

        if (age >= 18){
            System.out.println("Adult: Vote, Drive");
        }

        else if  (age > 13 && age < 18) {
            System.out.println("Teenager");
        }
        else {
            System.out.println("not adult");
        }
*/

/*
    Income Tax Calculator:-
    income < 5L
    0% tax

    income between 5-10L
    20% tax

    income > 10L
    30% tax

     Scanner sc = new Scanner(System.in);
        System.out.println("Enter your income: ");
        int income = sc.nextInt();
        int tax;

        if (income < 500000) {
            tax = 0;
        } else if (income >= 500000 && income < 1000000) {
            tax = (int)(income * 0.2);
        }
        else {
            tax = (int)(income * 0.3);
        }

        System.out.println("Your tax is: "+tax);
        System.out.println("Your total income is: "+(income-tax));
*/

/*
        Print the largest of 3:-
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your 1st no: ");
        int a = sc.nextInt();
        System.out.println("Enter your 2nd no: ");
        int b = sc.nextInt();
        System.out.println("Enter your 3rd no: ");
        int c = sc.nextInt();

        if ((a >=b) && (a >=c)) {
            System.out.println("A is largest of 3");
        } else if (b >= c) {
            System.out.println("B is largest of 3");
        } else {
            System.out.println("C is largest of 3");
        }

*/
/*
    Print if number is Odd or Even:-
    Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if ((n % 2) == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
*/

/*
       Ternary Operator:-

        int number = 4;
        String type = (number % 2 == 0) ? "even" : "odd";
        System.out.println(type);
*/

/*
       Check if a student will Pass or Fail:-
       marks >= 33 PASS
       marks < 33 FAil

        int marks = 67;

        String reportCard = marks >= 33 ? "PASS" : "FAIL";
        System.out.println(reportCard);
*/


//        Switch Statement:-
//        int number = 2;
//        switch (number) {
//            case 1 : System.out.println("Samosa");
//                    break;
//            case 2 : System.out.println("Burger");
//                    break;
//            case 3 : System.out.println("Mango Shake");
//                    break;
//            default: System.out.println("we wake up");
//        }

//        Calculator:-
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a : ");
        int a = sc.nextInt();
        System.out.println("enter b : ");
        int b = sc.nextInt();
        System.out.println("enter operator(+, -, *, /, %) : ");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+' : System.out.println(a+b);
                        break;

            case '-' : System.out.println(a-b);
                        break;

            case '*' : System.out.println(a*b);
                        break;

            case '/' : System.out.println(a/b);
                        break;

            case '%' : System.out.println(a%b);
                        break;
            default: System.out.println("Wrong Operator");
        }


    }
}