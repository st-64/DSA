/*
O(1): Constant time. The operation doesn't depend on the input size.
O(n): Linear time. The operation scales directly with the size of the input.
O(log n): Logarithmic time. The operation divides the problem size (e.g., binary search).
O(n²): Quadratic time. The operation involves nested loops.
O(n log n): Linearithmic time. Common in efficient sorting algorithms.
O(n³): Cubic time. Involves three nested loops.
O(2^n): Exponential time. The operation doubles with each additional element.
O(n!): Factorial time. Involves generating permutations or combinations.
*/

public class Main {

    public static void main(String[] args) {
        int[] arr = {1, 4, 5, 2, 3};
//        int[] arr = {1, 2, 3, 4, 5};
        String []str = {"z", "a", "b", "c", "e"};
        Exponetiation ex = new Exponetiation();

        LiveClass.printStr(str);
        int c = LiveClass.printI(6, 2);
        System.out.println(c);
        LiveClass.q1(6);
        LiveClass lc = new LiveClass();
        System.out.println("floor sqrt:" + lc.floorSqrt(80));
        System.out.println("floor sqrt:" + lc.floorSqrt1(1000));
        System.out.println("a: " + lc.printA(0, 5));

        int largest = Integer.MIN_VALUE;
        // Straight line/y = ax+b
//        time is a function of N . O(n)
        //case 1
        for (int j : arr) {
            if (largest < j) {
                largest = j;
            }
        }
//        System.out.println(largest);
        // Straight line/y = constant value
        //time is not a function of N and time is constant. O(1)
        // case 2 : Sorted array
//        System.out.println(arr[arr.length - 1]);

        //Big O Notation : Upper Bound
        /*
        worst case
        time => f(n)
        f(n) = O(g(n)) || f(n) = an^2 + bn + c
        TM = O(g(n))

        lim
        n->infinity |f(n)|/g(n) < infinity
        f(n) = n^2 + 2n + 2
        g(n) = n^2 = O(n^2)

        lim
        n->infinity n^2+2n+2/n^2
        = n^2/n^2 + 2n/n^2 + 2/n^2
        = 1+0+0 = 1
        L.H.S = 1 < infinity


        Big omega Notation: Lower bound
        best case

        Big theta Notation: Lower bound == Upper Bound
        average case

        Space Complexity -> memory/space:
        *Heap memory
        *Stack memory



        */

        /*
        O(1)	Constant time ||	Accessing an array element
        O(log n)	Logarithmic time ||	Binary search
        O(n)	Linear time ||	Finding max in an unsorted array
        O(n log n)	Linearithmic time || Merge sort, quicksort
        O(n²)	Quadratic time ||	Bubble sort, insertion sort
        O(n³)	Cubic time || Algorithms with 3 nested loops
        O(2^n)	Exponential time  || Brute force for combinatorial problems
        O(n!)	Factorial time || Brute force traveling salesman problem

        */
        //Loops : Simple Loop
        int n = 50;
        for (int i = 0; i < n; i++) {
//            System.out.println(i); // O(n*k) = O(n)
        }

        //Nested Loop 1
        /*
        0 to n-1 = n(n-1)/2
        = [n^2-n/2] * k
        = [O(n^2-n/2)] * k      1. remove constant
        = O(n^2-n)              2. find largest
        = O(n^2)
        */
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                //some constant work
                //is done in this loop
            }
        }

        //Nested Loop 2
        /*
        0 to (n-1) = k [n(n-1)/2]
        = k [n^2-n/2]
        = O(kn^2-kn/2)    1. remove constant
        = O(n^2-n)        2. find largest
        = O(n^2)
        */

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                //some constant work
                //is done in this loop
            }
        }

        //Nested Loop 3
        //O(n/k)×O(k)=O(n)
        //some k < n
//        int k = 5;
//        int printNum = 1;
//        for (int i = 0; i < n; i = i + k) {
//            for (int j = 1; j <= k; j++, printNum++) {
//                //some constant work
//                //is done in this loop
//
//                System.out.print(printNum + " ");
//            }
//
//            System.out.println();
//        }

//        bubbleSort(arr);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println("Bubble Sort completed!");
//        System.out.println(binarySearch(arr, 1));

//        System.out.println(fact(5));
//        System.out.println(sum(4));
//        System.out.println(fibNum(4));
//        mergeSort(arr, 0, arr.length-1);
//        printArr(arr);
//        System.out.println(ex.expo(2, 4));


    }

    //Bubble Sort  Worst & Best case
    /*
    normal bubble sort time complexity is big O(n^2) but
    when it is an optimized bubble sort then it will be big O(n).
    Note : If array is already sorted then it will be work.
    worst case: O(n^2)
    best case: O(n)
    */
    public static void bubbleSort(int[] arr) {
        for (int turn = 0; turn < arr.length - 1; turn++) {
//            boolean swap = false;
            for (int j = 0; j < arr.length - 1 - turn; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

//                    swap = true;
                }
            }
//            if (!swap) {
//                break;
//            }
        }
    }

    //Binary Search
    /*
    n/2^k = 1
    = n = 2^k
    = log2n = k
    loop runs = k
    TC = O(k*p)
    = O(log n * p)
    TC = O(log n)
    */
    public static int binarySearch(int[] numbers, int key) {
        int start = 0;
        int end = numbers.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (numbers[mid] == key) {
                return mid; // Key found, return the index
            } else if (numbers[mid] < key) {
                start = mid + 1; // Search the right half
            } else {
                end = mid - 1; // Search the left half
            }
        }

        return -1; // Key not found
    }

    //    find factorial of a number
    //Total Work done = (no. of calls * work in each call)
    //WD = n*k = O(n)
    // we have find out of this
    // factorial of a numbers Time complexity is O(n).
    //Space Complexity = (max depth * memory in each call)
    //sc = n*k = O(n)
    public static int fact(int n) {
        System.out.println("fact(" + n + ") called");
        if (n == 0) {
            return 1;
        }
        int fn = n * fact(n - 1);
        System.out.println("Returning " + fn + " for fact(" + n + ")");
        return fn;
    }

    //    sum of N natural numbers
    //TC = WD = no. of calls * work in each call
    //TC = O(n*k) = O(n)
    //SC = max depth * work in each memory
    //SC = O(n*k) = O(n)
    public static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        int fnm1 = sum(n - 1);
        return n + fnm1;
    }

    //print Nth fibonacci number
    //TC = WD = no. of calls * work in each call
    //TC = O(2^n)
    //SC = max depth * work in each memory
    //SC = O(n*k) = O(n)
    public static int fibNum(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        return fibNum(n - 1) + fibNum(n - 2);
    }

    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    //merge sort
    /*
    T(n) = 2T(n/2) + nk
    2T(n/2) = 4T(n/4) + 2 n/2 k
    4T(n/4) = 8T(n/8) + 4 n/4 k
    4T(n/8) = 16T(n/16) + 8 n/8 k
    T(n) = T(1) = O(n) + Xnk i.e. x = logn
    T(n) = O(1) + (logn)(nk)
    T(n) = n logn
     */
    public static void mergeSort(int[] arr, int si, int ei) {
        //base case
        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;
        mergeSort(arr, si, mid); //left part
        mergeSort(arr, mid + 1, ei); //right part

        merge(arr, si, ei, mid); //O(n)
    }

    public static void merge(int[] arr, int si, int ei, int mid) {
        int[] temp = new int[ei - si + 1];
        int i = si; //iterator for left part
        int j = mid + 1; //iterator for right part
        int k = 0; //iterator for temp arr

        while (i <= mid && j <= ei) { //while1
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        //left part
        while (i <= mid) { //while2
            temp[k++] = arr[i++];
        }

        //right part
        while (j <= ei) { //while3
            temp[k++] = arr[j++];
        }

        //while1 + while2 + while3 = O(n)

        //copy temp to original arr
        for (k = 0, i = si; k < temp.length; k++, i++) { //worst case = O(n)
            arr[i] = temp[k];
        }
        /*
        finally we will be find out the time complexity is O(n) + O(n) = O(2n) = O(n)
        and space complexity is O(n) because merge function use extra auxiliary array
        */
    }

}