//Square Matrix:
public class P1 {
    public static void main(String[] args) {
        int n = 5;
//       inner loop(line)
        for (int i = 1; i <= n; i++){ // Row
//      outer loop(Star)
            for (int j = 1; j <= n; j++){ // Col
                System.out.print("* ");
            }
//           next-line
            System.out.println();
        }
    }
}