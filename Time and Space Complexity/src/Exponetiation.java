public class Exponetiation {
    //    print x to the power n
    /*
    WD = no. of calls * Work in each call
    WD = n * k
    TC = O(n)
    Space Complexity = (max depth * memory in each call)
    SC =
    */
    public static int expo(int x, int n) {
        if (n == 0) { //constant time
            return 1;
        }
//        int pow = expo(x, n-1);
        return x*expo(x, n-1);
    }

    //    print x to the power n (optimized approach) part 1
    public  static long expoOpt(long x, long n) {
        if (n == 0) {
            return 1;
        }
        long halfPowSq = expoOpt(x, n/2) * expoOpt(x, n/2);

        if (n % 2 != 0) {
            halfPowSq = x * halfPowSq;
        }
        return halfPowSq;
    }

    //    print x to the power n (optimized approach) part 2
    public  static long expoOpt2(long x, long n) {
        if (n == 0) {
            return 1;
        }
        long halfPow = expoOpt(x, n/2);
        long halfPowSq = halfPow * halfPow;

        if (n % 2 != 0) {
            halfPowSq = x * halfPowSq;
        }

        return halfPowSq;
    }

}