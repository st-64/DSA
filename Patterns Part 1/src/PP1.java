public class PP1 {
    public static void main(String[] args) {
/*
        Print star pattern
        for (int line = 1; line <= 4; line++) {
            for (int star = 1; star <= line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
*/

/*
        Print Inverted-Star pattern
        int n=4;
        for (int line = 1; line<=n; line++){
            for (int star = 1; star<=n-line+1; star++){
                System.out.print("*");
            }
            System.out.println();
        }
*/

/*
        Print Half-Pyramid Pattern
        int n = 4;
        for (int line = 1; line <= n; line++) {
            for (int num = 1; num <= line; num++) {
                System.out.print(num);
            }
            System.out.println();
        }
*/
        int n = 4;
        char ch = 'A';
//        outer loop
        for (int line = 1; line <= n; line++) {
//            inner loop
            for (int chars = 1; chars <= line; chars++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }

    }
}