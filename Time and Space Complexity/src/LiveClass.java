public class LiveClass {
    public static void printStr(String[] str) {
        boolean isFound = false;
        for (int i = 0; i < str.length; i++) {
            if (str[i].equals("e")) {
                System.out.println("e");
                isFound = true;
                return;
            }
            if (!isFound) {
                System.out.println("Not found");
                return;
            }
        }
    }

    //Q1
    public static void q1(int n) {
        for (int i = n / 2; i < n; i++) { // n/2
            for (int j = 2; j < n; j *= 2) { //logn
                System.out.println("Hello World!");
            }
        }
        /*
        TC = n/2*O(logn) = O(n/2*logn)
        TC = O(n logn)
        */
    }

    //Q2
    public static int printI(int n, int k) {
        int counter = 0;
        for (int i = 0; i < n; i++) {
            i *= k;
            System.out.print(i + " ");
            counter++;
        }
        return counter;
    }

    /*
    Q3:
    Algorithm A and B have a worst-case running time of O(n) and O(logn),
    respectively. Therefore, Algorithm B always runs faster than algorithm A.
    i: true, ii:False
    The answer is false because some cases algorithm A faster than algorithm B.
    */

    /*
    Q4:
    We will be find out the time complexity of floorSqrt is O(sqrtOfn).
    */
    int floorSqrt(int x) {
        if (x == 0 || x == 1) {
            return x;
        }

        int i=1, result = 1;
         while (result <= x) {
            i++;
            result = i*i;
        }
        return i-1;
    }

    /*
    Time Complexity:
    The binary search method has a time complexity of 𝑂(log𝑥)
    which is much more efficient than the initial approach
    with O(sqrtOfx).
    */
    int floorSqrt1(int x) {
        if (x == 0 || x == 1) {
            return x;
        }

        int low = 1, high = x / 2, result = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midSq = mid * mid;

            if (midSq == x) {
                return mid;  // Exact square root
            } else if (midSq < x) {
                low = mid + 1;
                result = mid;  // Track the closest value less than or equal to sqrt(x)
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    //Q5
    int printA(int a, int n) {
        for(int i=0; i<n; ++i) {
            for (int j = n; j > i; --j) {
                a = a + i + j;
            }
        }
        return a;
    }

}