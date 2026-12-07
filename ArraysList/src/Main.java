import java.util.*;
//import java.util.ArrayList;
//import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        //It is in C++ is called Vectors and in java it is called Collections Framework.
        //ClassName<dataTypeName> objectName = new ClassName<>();
        ArrayList<Integer> list = new ArrayList<>();

        //Operations in ArrayList
        // Add Element TC: O(1)
        list.add(5); //5 6 1 2 3 4
        list.add(6);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
//        list.add(1, 15); TC: O(n)
//        System.out.println(list);

        // Get Element TC: O(1)
//        System.out.println(list.get(0));

        // Remove Element TC: O(n)
//        list.remove(0);
//        System.out.println(list);

        //Set Element at index  TC: O(n)
//        list.set(0, 10);
//        System.out.println(list);

        //Contains Elements TC: O(n)
//        System.out.println(list.contains(2));
//        System.out.println(list.contains(15));

        //Size of ArrayList
//        System.out.println("ArrayList size: " + list.size());

        //Print the arraylist
//        for (int i = 0; i < list.size(); i++) {
//            System.out.print(list.get(i) + " ");
//        }
//        System.out.println();
        //Print reverse of an ArrayList
//        for (int i = list.size()-1; i >= 0; i--) {
//            System.out.print(list.get(i) + " ");
//        }

        //Find Maximum in an ArrayList.   TC:O(n)
//        int max = Integer.MIN_VALUE;
//        for (int i = 0; i < list.size(); i++) {
//            if (max < list.get(i)) {
//                max = list.get(i);
//            }
//            max = Integer.max(max, list.get(i));
//        }
//        System.out.println("Maximum element : " + max);

        //Swap 2 Numbers
//        int idx1 = 1;
//        System.out.println(list);
//        int idx2 = 3;
//        swap(list, idx1, idx2);
//        System.out.println(list);

        //Sorting an ArrayList
//        Collections is a class and Collection is an interface.

//        System.out.println(list);
//        Collections.sort(list); //It is sorted in Ascending Order
//        System.out.println(list);

        //descending order
//        Collections.sort(list, Collections.reverseOrder());
        //Comparator - fnx logic . eg:- "ABCD" "abcd"
//        System.out.println(list);

        //Multi-Dimensional ArrayList
//        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
//        ArrayList<Integer> list1 = new ArrayList<>();
//        ArrayList<Integer> list2 = new ArrayList<>();
//        ArrayList<Integer> list3 = new ArrayList<>();
//        list1.add(1); list1.add(2);
//        mainList.add(list1);
//
//        ArrayList<Integer> list2 = new ArrayList<>();
//        list2.add(3); list2.add(4);
//        mainList.add(list2);
//
//        System.out.println(mainList);

//        for (int i = 0; i < mainList.size(); i++) {
//            ArrayList<Integer> currList = mainList.get(i);
//            for (int j = 0; j < currList.size(); j++) {
//                System.out.print(currList.get(j) + " ");
//            }
//            System.out.println();
//        }
//        for (int i = 1; i <= 5; i++) {
//            list1.add(i); // 1 2 3 4 5
//            list2.add(i*2); // 2 4 6 8 10
//            list3.add(i*3); // 3 6 9 12 15
//        }
//        mainList.add(list1);
//        mainList.add(list2);
//        mainList.add(list3);
//        list2.remove(3);
//        list2.remove(2);
//
//        System.out.println(mainList);
//        for (int i = 0; i < mainList.size(); i++) {
//            ArrayList<Integer> currList = mainList.get(i);
//            for (int j = 0; j < currList.size(); j++) {
//                System.out.print(currList.get(j) + " ");
//            }
//            System.out.println();
//        }

        //Container with Most Water
        /*
        For given n lines on n-axis, use 2 lines to form a container such that it holds maximum water.
        height =[1,8,6,2,5,4,8,3,7]
        */
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(storeWater(height));


        //Pair sum -1
        //Find if any pair in a Sorted ArrayList has a Target sum.
        //lis = [1, 2, 3, 4, 5, 6] target = 5
//        System.out.println(pairSum1(list, 15));

        //Pair sum - 1 (Optimized Approach)
        //Find if any pair in a Sorted ArrayList has a Target sum.
        //lis = [1, 2, 3, 4, 5, 6] target = 5
//        System.out.println(pairSum1Opt(list, 3));

        //Pair sum - 2 (Optimized Approach)
        //Find if any pair in a Sorted ArrayList has a Target sum.
        //lis = [1, 2, 3, 4, 5, 6] target = 5
        System.out.println(pairSum2Opt(list, 5));
    }
    public static void swap(ArrayList<Integer> list, int idx1, int idx2) {
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }

    //Bruteforce Approach
//    public static int storeWater(ArrayList<Integer>height) {
//        int maxWater = 0;
//        for (int i = 0; i < height.size(); i++) {
//            for (int j = i+1; j < height.size(); j++) {
//                int ht = Math.min(height.get(i), height.get(j));
//                int width = j-i;
//                int currWater = ht * width;
//                maxWater = Math.max(maxWater, currWater);
//            }
//        }
//        return maxWater;
//    }

    //2 pointer approach
    public static int storeWater(ArrayList<Integer>height) {
        int maxWater = 0;
        int lp = 0;
        int rp = height.size()-1;

        while (lp < rp) {
            //calculate water area
            int ht = Math.min(height.get(lp), height.get(rp));
            int width =  rp-lp;
            int currWater = ht * width;
            maxWater = Math.max(maxWater, currWater);

            //update ptr
            if (height.get(lp) < height.get(rp)) {
                lp++;
            } else {
                rp--;
            }
        }
        return maxWater;
    }

    //Pair Sum 1
    //Bruteforce
    public static boolean pairSum1(ArrayList<Integer> list, int target) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i+1; j < list.size(); j++) {
                if (list.get(i) + list.get(j) == target) {
                    return true;
                }
            }
        }
        return false;
    }

    //pair sum 2
    //2 pointer Approach
    public static boolean pairSum1Opt(ArrayList<Integer> list, int target) {
        int lp = 0;
        int rp = list.size()-1;

        while (lp != rp) {
            //case 1
            if (list.get(lp) + list.get(rp) == target) {
                return true;
            }

            //case 2
            if (list.get(lp) + list.get(rp) < target) {
                lp++;
            } else {
                //case 3
                rp--;
            }
        }
        return false;
    }

    public static boolean pairSum2Opt(ArrayList<Integer> list, int target) {
        int bp = -1;
        int n = list.size();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > list.get(i+1)) { //breaking point
                bp = i;
                break;
            }
        }

        int lp = bp+1; //smallest
        int rp = bp; //largest

        while (lp != rp) {
            //case 1
            if (list.get(lp) + list.get(rp) == target) {
                return true;
            }

            //case 2
            if (list.get(lp) + list.get(rp) < target) {
                lp = (lp+1) % n;
            } else {
                //case 3
                rp = (n+rp-1) % n;
            }
        }
        return false;
    }
}