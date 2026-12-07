import java.util.*;

public class Main {
    public static void main(String[] args) {
        //create a string
//        String str = "Hello World";
//        String str1 = new String("Hello World");
//        System.out.println(str);
//        System.out.print(str1);


        //I/O in Strings
//        Scanner sc = new Scanner(System.in);
//        String str;
//        String str1 = new String();
//
//        System.out.println("Enter your full nick name: ");
//        str = sc.nextLine();
//        System.out.println("Enter your full School name: ");
//        str1 = sc.nextLine();
//
//        System.out.println("nick name: " + str);
//        System.out.println("School name: " + str);

        //String length
//        System.out.println("Length of School name is : " + str.length());

        //String Concatenate
//        String fName = "Nabin";
//        String lName = "Tripathy";
//        String fullName = fName + lName;
//        System.out.println(fullName);
//        System.out.print(fName + " " + lName);

        //Accessing each character in String
//        System.out.println(fullName.charAt(0));
//        for (int i = 0; i < fullName.length(); i++) {
//            System.out.print(fullName.charAt(i));
//        }

        //Check if a String is Palindrome or not
        String str = "madsam";
        System.out.println(str.charAt(4));

        if (isPalindrome(str)) {
            System.out.println(str + " is a Palindrome");
        } else {
            System.out.println(str + " is not a Palindrome");
        }

        String [] fruit = {"apple", "mango", "orange", "applesez"};
        System.out.println(largestString(fruit));
    }

    //Check if a String is Palindrome or not
    public static boolean isPalindrome(String str) {
        int n = str.length();
        System.out.println("Length of str is: " + n);
        for (int i = 0; i < n/2; i++) {
            if (str.charAt(i) != str.charAt(n-i-1)) {
                return false;
            }
        }
        return true;
    }

    public static String largestString(String [] str3) {
        String largest = str3[0];
        for (int i = 1; i < str3.length; i++) {
            if (largest.compareTo(str3[i]) < 0) {
                largest = str3[i];
            }
        }
        return largest;
    }
}