//X patterns

public class P7 {
    public static void main(String [] args) {
        int n = 5;
        for (int line = 1; line <= n; line++) {
            for (int star = 1; star <= n; star++) {
                if (star-line == 0 || star+line == n+1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
