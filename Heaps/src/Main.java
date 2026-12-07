/*
Heaps/Priority Queues:
    Concepts of PQs

    PQs in JCF:
        add()  O(logn)
        remove() O(logn)
        peek() O(1)
        PriorityQueue<datatype> objName = new PriorityQueue<>();

    Heap:
        Visualization -> Heap(BT)
        Implement -> Array/AL

        Heaps are Two types :
            1.Max Heap
                 10
                /  \
               4    5
              / \
             1   2
            (Max Priority)

            2.Min Heap
                 1
                / \
               2   4
              / \
             5   10
           (Min Priority)

        1.Binary Tree
            -At most 2 children

        2.Complete Binary Tree
             -CBT is a BT in which all thr level are completely
              filled except possibly the last one, which is filled
              from left to right.

        3.Heap Order Property
            Children >= Parent(maxHeap)
            Children <= Parent(maxHeap)

        Which is a CBT?

    Heap is not implemented as a Class
        nodes(tree) : O(n) + extra time(add-> O(logn))
        Heap as an array/arraylist
            -tree: parent-child(minHeap par<=child)
            -AL:    ||  CBT
                 2
                / \
               3   4
              / \
             5   10

            idx:    0  1  2  3   4
            Array: [2, 3, 4, 5, 10]

            (node)idx = i
            leftChild = 2*i+1
            rightChild = 2*i+2

    Insert In Heap
        1.add at last idx
        2. fix heap:
        while(childVal < parVal)
            swap(child, par)

        P-C :
            i
            left = 2*i+1
            right = 2*i+2

        C-P :
       (x)  (x-1)/2

        TC :
            levels : O(logn)
            (n nodes)


*/

import java.util.*;

public class Main {
    static class Student implements Comparable<Student> { //overriding
        String name;
        int rank;

        public Student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2) {
            return this.rank-s2.rank;
        }
    }

    //Heaps
    static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        //Insert in Heap
        //add in minHeap
//        public void add(int data) { //O(logn)
//            //add at last idx
//            arr.add(data);
//
//            int x = arr.size()-1; //x is child index
//            int par = (x-1)/2; // par index
//
//            while (arr.get(x) < arr.get(par)) { //O(logn)
//                //swap
//                int temp = arr.get(x);
//                arr.set(x, arr.get(par));
//                arr.set(par, temp);
//
//                x = par;
//                par = (x-1)/2;
//            }
//        }

        //add in maxHeap
        public void add(int data) { //O(logn)
            //add at last idx
            arr.add(data);

            int x = arr.size()-1; //x is child index
            int par = (x-1)/2; // par index

            while (arr.get(x) > arr.get(par)) { //O(logn)
                //swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x-1)/2;
            }
        }

        //Get Min/Max in Heap(peek)
        public int peek() {
            return arr.get(0);
        }

        /*
        Delete in Heap
             (Min Heap)
                 2
                / \
               3   4
              / \
             5   10

        1. 1st and last node swap
        2. remove last index
            arr.remove(arr.size()-1)
        3. fix my heap
            heapify O(logn)
                left = 2*i+1
                right = 2*i+2
                min = (i, left, right)
                swap with root(i)
        */

        //heapify for minHeap
//        private void heapify(int i) {
//            int left = 2*i+1;
//            int right = 2*i+2;
//            int minIdx = i;
//
//            if (left < arr.size() && arr.get(minIdx) > arr.get(left)) {
//                minIdx = left;
//            }
//
//            if (right < arr.size() && arr.get(minIdx) > arr.get(right)) {
//                minIdx = right;
//            }
//
//            if (minIdx != i) {
//                //swap
//                int temp = arr.get(i);
//                arr.set(i, arr.get(minIdx));
//                arr.set(minIdx, temp);
//
//                heapify(minIdx);
//            }
//        }

        //heapify for maxHeap
        private void heapify(int i) {
            int left = 2*i+1;
            int right = 2*i+2;
            int maxIdx = i;

            if (left < arr.size() && arr.get(maxIdx) < arr.get(left)) {
                maxIdx = left;
            }

            if (right < arr.size() && arr.get(maxIdx) < arr.get(right)) {
                maxIdx = right;
            }

            if (maxIdx != i) {
                //swap
                int temp = arr.get(i);
                arr.set(i, arr.get(maxIdx));
                arr.set(maxIdx, temp);

                heapify(maxIdx);
            }
        }

        public int remove() {
            int data = arr.get(0);

            //step1 - swap first and last
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            //step2 - delete last
            arr.remove(arr.size()-1);

            //step3 - heapify
            heapify(0);
            return data;
        }

        //isEmpty
        public boolean isEmpty() {
            return arr.size() == 0;
        }

        /*
        Heap Sort: O(nlogn)
        -> ascending(maxHeap)
        -> descending(minHeap)

        */
        private void heapify(int []arr, int i, int size) {
            int left = 2*i+1;
            int right = 2*i+2;
            int maxIdx = i;

            if (left < size && arr[left] > arr[maxIdx]) {
                maxIdx = left;
            }

            if (right < size && arr[right] > arr[maxIdx]) {
                maxIdx = right;
            }

            if (maxIdx != i) {
                //swap
                int temp = arr[i];
                arr[i] = arr[maxIdx];
                arr[maxIdx] = temp;

                heapify(maxIdx);
            }
        }

        public void heapSort(int []arr) { //O(2nlogn) -> O(nlogn)
            //step1 - build maxHeap
            int n = arr.length;
            for (int i = n/2; i >= 0; i--) { // //O(n/2logn) -> O(nlogn)
                heapify(arr, i, n); //O(logn)
            }

            //step2 - push largest at end
            for (int i = n-1; i > 0; i--) { // O(nlogn)
                //swap (largest-first with last)
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;

                heapify(arr, 0, i); //O(logn)
            }
        }
    }

    /*
    Nearby Cars:
    We are given N points in a 2D plane
    which are locations of N cars.
    If we are at the origin, print
    the nearest K cars.

    C0(3, 3)     K = 2
    C0(5, -1)
    C0(-2, 4)

    ans = C0 & C2
    */

    static class Point implements Comparable<Point> {
        int x;
        int y;
        int idx;
        int distSq;

        public Point(int x, int y,int idx, int distSq) {
            this.x = x;
            this.y = y;
            this.idx = idx;
            this.distSq = distSq;
        }

        @Override
        public int compareTo(Point p2) {
            return this.distSq-p2.distSq;
        }
    }

    /*
    Weakest Soldier
    We are an m*n binary matrix of 1's(soldiers) and 0's(civilians).
    The soldiers are positioned in front of the civilians. That is,
    all the 0's in each row.

    A row i is weaker than a row j if one of the following is true:
        -The number of soldiers in the row i is less than the number
        of soldiers in row j.
        -Both rows have the same number of soldiers and i<j.
    Find the K weakest rows.

    m = 4, n = 4, k = 2     ans = row0 & row2
    1 0 0 0
    1 1 1 1
    1 0 0 0
    1 0 0 0
    */

    static class Row implements Comparable<Row> {
        int soldiers;
        int idx;

        public Row(int soldiers, int idx) {
            this.soldiers = soldiers;
            this.idx = idx;
        }

        @Override
        public int compareTo(Row r2) {
            if (this.soldiers == r2.soldiers) {
                return this.idx- r2.idx;
            } else
                return this.soldiers - r2.soldiers;
        }
    }

    /*
    Sliding Window Maximum (Hard*) O(nlogk)
        -Maximum of all Subarrays of Size K
        1,2,3,4,5,6,7,8,9,10    K = 3

        ans = 3,4,5,6,7,8,9,10
    */
    static class Pair implements Comparable<Pair> {
        int val;
        int idx;

        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }

        @Override
        public int compareTo(Pair p2) {
            /*
            ascending
            return this.val - p2.val
            */
            return p2.val-this.val;
        }
    }

    public static void main(String[] args) {
//        PriorityQueue<Integer> pq = new PriorityQueue<>();
//        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
//        pq.add(3); //(logn)
//        pq.add(4);
//        pq.add(1);
//        pq.add(7);
//        System.out.println(pq);
//        while (!pq.isEmpty()) {
//            System.out.print(pq.peek() + " "); //(1)
//            pq.remove(); //(logn)
//        }

        //Rank Wise Selection
//        PriorityQueue<Student> pq = new PriorityQueue<>();
        //Percentage Wise Selection
//        PriorityQueue<Student> pq = new PriorityQueue<>(Comparator.reverseOrder());
//        pq.add(new Student("A", 4));
//        pq.add(new Student("B", 5));
//        pq.add(new Student("C", 2));
//        pq.add(new Student("D", 12));
//
//        while (!pq.isEmpty()) {
//            System.out.println(pq.peek().name+" -> "+pq.peek().rank);
//            pq.remove();
//        }


        /*
        Heap:
            Heaps are Two types :
            1.Max Heap
                 10
                /  \
               4    5
              / \
             1   2
            (Max Priority)

            2.Min Heap
                 1
                / \
               2   4
              / \
             5   10
            (Min Priority)
        */

//        Heap h = new Heap();
//        h.add(3);
//        h.add(4);
//        h.add(1);
//        h.add(5);
//        h.add(2);
//
//        while (!h.isEmpty()) {
//            System.out.println(h.peek());
//            h.remove();
//        }

//        Heap pq = new Heap();
//        pq.add(3);
//        pq.add(4);
//        pq.add(1);
//        pq.add(5);
//        pq.add(2);
//
//        while (!pq.isEmpty()) { //heap sort
//            System.out.println(pq.peek());
//            pq.remove();
//        }

        //Heap Sort
//        Heap h = new Heap();
//        int [] arr = {1, 2, 4, 5, 3};
//        for (int i: arr) {
//            System.out.print(i + " ");
//        }
//        System.out.println();
//        h.heapSort(arr);
//        for (int i: arr) {
//            System.out.print(i + " ");
//        }
//        System.out.println();
        
        //Nearby Cars
//        int [][] pts = {{3,3}, {5, -1}, {-2, 4}};
//        int k = 2;
//
//        PriorityQueue<Point> pq = new PriorityQueue<>();
//        for (int i = 0; i < pts.length; i++) {
//            int distSq = pts[i][0]*pts[i][0] + pts[i][1]*pts[i][1];
//            pq.add(new Point(pts[i][0], pts[i][1], i, distSq));
//        }
//
//        for (int i = 0; i < k; i++) {
//            System.out.println("C"+pq.remove().idx);
//        }
        /*
        Connects N Ropes
        Given are N ropes of different lengths,
        the task is to connect these ropes into
        one rope with minimum cost, such that the
        cost to connect two ropes is equal to the
        sum of their lengths.

        ropes = (4, 3, 2, 6)
        ans = 29

        connect 2 & 3 [5]
        connect 5 & 4 [9]
        connect 9 & 6 [15]
        */

//        int []ropes = {2, 3, 3, 4, 6};
//        int []ropes = {4, 3, 2, 6};
//
//        PriorityQueue<Integer> pq = new PriorityQueue<>();
//        for (int rope : ropes) {
//            pq.add(rope);
//        }
//        System.out.println(pq);
//
//        int cost = 0;
//        while (pq.size() > 1) {
//            int min = pq.remove();
//            int min2 = pq.remove();
//            cost += min + min2;
//            pq.add(min+min2);
//        }
//
//        System.out.println("cost of connecting n ropes = " + cost);

//        int [][]army = {{1, 0, 0, 0},
//                        {1, 1, 1, 1},
//                        {1, 0, 0, 0},
//                        {1, 0, 0, 0}};
//        int k = 2;
//        PriorityQueue<Row> pq = new PriorityQueue<>();
//
//        for (int i = 0; i < army.length; i++) {
//            int count = 0;
//            for (int j = 0; j < army[0].length; j++) {
//                count += army[i][j] == 1 ? 1 : 0;
//            }
//
//            pq.add(new Row(count, i));
//        }
//
//        for (int i = 0; i < k; i++) {
//            System.out.println("row" + pq.remove().idx);
//        }

        //Sliding Window Maximum
        int []arr = {1,3,-1,-3,5,3,6,7};
        int k = 3; //Window size
        int []res = new int[arr.length-k+1];

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        //1st window
        for (int i = 0; i < k; i++) {
            pq.add(new Pair(arr[i], i));
        }

        res[0] = !pq.isEmpty() ? pq.peek().val : 0;

        for (int i = k; i < arr.length; i++) {
            while (pq.size() > 0 && pq.peek().idx <= (i-k)) {
                pq.remove();
            }
            pq.add(new Pair(arr[i], i));
            res[i-k+1] = !pq.isEmpty() ? pq.peek().val : 0;
        }

        //print result
        for (int re : res) {
            System.out.print(re + " ");
        }
        System.out.println();
    }
}