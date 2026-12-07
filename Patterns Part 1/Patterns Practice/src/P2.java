//Bottom left triangle

public class P2 {
    public static void main (String [] args) {
        int n = 5;

/*
        for (int line = 1; line <= n; line++){
            for (int star = 1; star <= line; star++){
                System.out.print("* ");
            }
            System.out.println();
        }
*/

        for (int line = 1; line <= n; line++){
            for (int star = 1; star <= n; star++){
                if (line-star >= 0) {
                    System.out.print("* ");
                }

            }
            System.out.println();
        }

    }
}
