public class Recursion {
//    print numbers in decreasing order
    public static void printDec (int n) {
        if (n == 1) {
            System.out.print(n);
            return;
        }
        System.out.print(n + " ");
        printDec(n-1);

    }
//   print numbers in increasing order
    public static void printInc (int n) {
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }
        printInc(n-1);
        System.out.print(n + " ");
    }
//    find factorial of a number
    public static int fact (int n) {
        System.out.println("fact(" + n + ") called");
        if (n == 0) {
            return 1;
        }
        int fn = n * fact(n-1);
        System.out.println("Returning " + fn + " for fact(" + n + ")");
        return fn;
    }

//    sum of N natural numbers
    public static int sum (int n) {
        if (n == 1) {
            return 1;
        }
        int fnm1 = sum(n-1);
        return n + fnm1;
    }

    //print Nth fibonacci number
    public static int fibNum (int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        return fibNum(n-1) + fibNum(n-2);
    }

//    check if a given number is sorted or not
    public static boolean isSorted(int []arr, int i) {
//        System.out.print(arr[i] + " ");
        if (i == arr.length-1) {
            return true;
        }
        if (arr[i] > arr[i+1]) {
            return false;
        }
        return isSorted(arr, i+1);
    }
//    WAF to find the first occurence of an element in an array
    public static int firstOcc(int []arr, int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }

        return firstOcc(arr, key, i+1);
    }

    //    WAF to find the last occurence of an element in an array
    public static int lastOcc(int []arr, int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        int isFound =  lastOcc(arr, key, i+1);
        if (isFound == -1 && arr[i] == key) {
            return i;
        }
        return isFound;

    }

//    print x to the power n
    public static int expo(int x, int n) {
        if (n == 0) {
            return 1;
        }
//        int pow = expo(x, n-1);
        return x*expo(x, n-1);
    }

//    print x to the power n (optimized approach)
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

//    tiling problem
    public static int tilingProblem(int n) {
//         base case
        if (n == 0 || n == 1) {
            return 1;
        }
//        vertical choice
        int fnm1 = tilingProblem(n-1);
//        horizontal choice
        int fnm2 = tilingProblem(n-2);

        int totalWays = fnm1 + fnm2;
        return totalWays;
    }

//    remove duplicates in a string
    public static void removeDuplicate(String str, int idx, StringBuilder newStr, boolean [] map) {
//        base case
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }

        char currChar = str.charAt(idx);
        if (map[currChar-'a'] == true) {
            //duplicate
            removeDuplicate(str, idx+1, newStr, map);
        } else {
            map[currChar-'a'] = true;
            removeDuplicate(str, idx+1, newStr.append(currChar), map);
        }
    }

//    Friends pairing problem
    public static int friendsPairing(int n) {
        
        //base 
        if (n == 1 || n == 2) {
            return n;
        }
        //choice
        //single
//        int fnm1 = friendsPairing(n-1);
//
//        //pair
//        int fnm2 = friendsPairing(n-2);
//        int pairWays = (n-1) * fnm2;
//
//        //total ways
//        int totalWays = fnm1 + pairWays;
//        return totalWays;
        return friendsPairing(n-1) + (n-1) * friendsPairing(n-2);
    }

//    print all binary strings of size N without consecutive ones
    public static void printBinStr(int n, int lastPlace, String str) {
        //base
        if (n == 0) {
            System.out.println(str);
            return;
        }

        printBinStr(n-1, 0, str+"0");
        if (lastPlace == 0) {
            printBinStr(n-1, 1, str+"1");
        }
    }

    public static void main(String [] args) {
        int n = 2;
//        printDec(n);
//        System.out.println();
//        printInc(n);
//        System.out.println(fact(n));
//        System.out.println(sum(n));
//        int [] arr = {1, 2, 3, 4, 0, 4, 6, 4, 8, 7, 6};
//        System.out.println(fibNum(n));
//        System.out.println(isSorted(arr, 0));

//        System.out.println(firstOcc(arr, 4, 0));
//        System.out.println(lastOcc(arr, 10, 0));
        System.out.println(expo(2, 4));
//        System.out.println(expoOpt(2, 4));
//        System.out.println(tilingProblem(4));

//        String str = "appnnacollege";
//        removeDuplicate(str, 0, new StringBuilder(""), new boolean[26]);

//        System.out.println(friendsPairing(n));

//        printBinStr(n, 0, "");
    }
}
