import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        //Activity Selection
        /*
        you are given n activities with their start and end times.
        Select the maximum no. of activities that can be performed
        by a single person, assuming that a person can only work on
        a single activity at a time. activities are sorted according
        to end time.

        start = [10, 12, 20]
        end = [20, 25, 30]

        ans = 2(A0, A2)
        */

/*
        int [] start = {0, 1, 3, 5, 5, 8};
        int [] end =   {6, 2, 4, 7, 9, 9};
*/

//        int [] start = {1, 3, 0, 5, 8, 5};
//        int [] end =   {2, 4, 6, 7, 9, 9};
//
//        //Sorting
//        int [][] activities = new int[start.length][3];
//        for (int i = 0; i < activities.length; i++) {
//            activities[i][0] = i;
//            activities[i][1] = start[i];
//            activities[i][2] = end[i];
//        }
//
//        //Lambda function -> shortForm of Comparator
//        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));
//
//        //end time basis sorted
//        int maxAct;
//        ArrayList<Integer> ans = new ArrayList<>();
//
//        //1st activity
//        maxAct = 1;
//        ans.add(0);
////        int lastEnd = end[0];
//        int lastEnd = activities[0][2];
//        for (int i = 1; i < activities.length; i++) {
//            if (activities[i][1] >= lastEnd) { //start[i] >= lastEnd
////                ans.add(i);
//                ans.add(activities[i][0]);
//                lastEnd = activities[i][2];
//                maxAct++;
//            }
//        }
//
//        System.out.println("max activities = " + maxAct);
//        for (int i : ans) {
//            System.out.print("A"+ i + " ");
//        }

        //Fractional Knapsack
        /*
        Given the weights and values of N items, put
        these items in a knapsack of capacity W to
        get the maximum total value in the knapsack.

        value = [60, 100, 120]
        weight = [10, 20, 30]
        W = 50
        ans = 240
        */

//        int [] val = {60, 100, 120};
//        int [] weight = {10, 20, 30};
//        int w = 50;
//
//        double [][] ratio = new double[val.length][2];
//        //0th col => idx, 1st => ratio
//
//        for (int i = 0; i < val.length; i++) {
//            ratio[i][0] = i;
//            ratio[i][1] = val[i] /(double) weight[i];
//        }
//
//        //Ascending Order
//        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));
//
//        int capacity = w;
//        int finVal = 0;
//        for (int i = ratio.length-1; i >= 0; i--) {
//            int idx = (int)ratio[i][0];
//            if (capacity >= weight[idx]) { //include full item
//                finVal += val[idx];
//                capacity -= weight[idx];
//            } else {
//                //include fractional item
//                finVal += (int)(ratio[i][1] * capacity);
//                capacity = 0;
//                break;
//            }
//        }
//        System.out.println("final value = " + finVal);
    /*
        Min Absolute Difference Pairs
        -Given two arrays A and B of equal length n.
        Pair each element of array A to an element
        in array B, such that sum s of absolute
        differences of all the pairs is minimum.

        A = [1, 2, 3]
        B = [2, 1, 3]
        ans = 0
    */

//        int [] A = {1, 2, 3};
//        int [] B = {2, 1, 3};
//        int [] A = {4, 1, 8, 7};
//        int [] B = {2, 3, 6, 5};
//
//        Arrays.sort(A);
//        Arrays.sort(B);
//
//        int minDiff = 0;
//        for (int i = 0; i < A.length; i++) {
//            minDiff += Math.abs(A[i]-B[i]);
//        }
//
//        System.out.println("min absolute diff of pairs = " + minDiff);

        /*
        Max Length chain of Pairs
        -You are given n pairs of numbers. In every pair,
        the first number is always smaller than the second
        number. A pair(c, d) can come after pair(a, b) if b<c.
        Find the longest chain which can be formed from a given
        set of pairs.

        pairs =
        (5, 24)
        (39, 60)
        (5, 28)
        (27, 40)
        (50, 90)
        */

//        int [][] pairs = {{0, 5, 24}, {1, 39, 60}, {3, 5, 28}, {4, 27, 40}, {5, 50, 90}};
//        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[2]));
//
//        ArrayList<Integer> ans = new ArrayList<>();
//
//        //1st Chain
//        ans.add(pairs[0][0]);
//        int chainLen = 1;
//        int chainEnd = pairs[0][2]; //Last selected pair end //chain end
//
////        int count=1;
//        for (int i = 0; i < pairs.length; i++) {
////            count++;
//            if (pairs[i][1] > chainEnd) {
//                chainLen++;
//                ans.add(pairs[i][0]);
//                chainEnd = pairs[i][2];
//            }
//        }
//
//        System.out.println("max length of chain = " + chainLen);
//        for (int i : ans) {
//            System.out.print("C" + i + " ");
//        }

        /*
        Indian Coins
        We are given an infinite supply of denominations
        [1, 2, 5, 10, 20, 50, 100, 500, 200]. find min no.
        of coins/notes to make change for a value V.

        V = 121
        ans = 3(100+20+1)

        V = 590
        ans = 4(500+50+20+20)
        */

//        Integer [] coins = {1, 2, 5, 10, 20, 50, 100, 200, 500};
//        Arrays.sort(coins, Collections.reverseOrder());
//
//        int countOfCoins = 0;
//        int amount = 299;
//        ArrayList<Integer> ans = new ArrayList<>();
//
//        for (int i = 0; i < coins.length; i++) {
//            if (coins[i] <= amount) {
//                while(coins[i] <= amount) {
//                    ans.add(coins[i]);
//                    amount -= coins[i];
//                    countOfCoins++;
//                }
//            }
//        }
//        System.out.print("total (min) coins used = " + countOfCoins +"(");
//        for (int i = 0; i < ans.size(); i++) {
//            if (i < ans.size()-1) {
//                System.out.print(ans.get(i) +", ");
//            } else {
//                System.out.println(ans.get(i) + ")");
//            }
//        }

        /*
        Job Sequencing Problem
        -Given an array of jobs where every job has a deadline
        and profit if the job is finished before the deadline.
        It is also given that every job takes a single unit of
        time, so the minimum possible deadline for any job is 1.
        Maximize the total profit if only one job can be scheduled
        at a time.

        Job A = 4, 20
        Job B = 1, 10
        Job c = 1, 40
        Job d = 1, 30

        ans = C, A
        */

//        int [][] jobsInfo = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};
//
//        ArrayList<Job> jobs = new ArrayList<>();
//
//        for (int i = 0; i < jobsInfo.length; i++) {
//            jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1]));
//        }
//
//        //Descending Order Sorting
//        jobs.sort((Obj1, Obj2) -> Obj2.profit - Obj1.profit);
//
//        ArrayList<Integer> seq = new ArrayList<>();
//        int time = 0;
//        for (Job curr : jobs) {
//            if (curr.deadline > time) {
//                seq.add(curr.id);
//                time++;
//            }
//        }
//
//        //print seq
//        System.out.println("max jobs = " + seq.size());
//        for (int i : seq) {
//            System.out.print(i + " ");
//        }
//        System.out.println();

        /*
        Chocola Problem (Hard) :
        We are given a bar of chocolate composed of m * n square
        pieces.One should break the chocolate into single squares.
        Each break of a part of the chocolate is charged a cost
        expressed by a positive integer. This cost does not depend
        on the size of the part that is being broken but only depends
        on the line the break goes along. Let us denote the costs of
        breaking along consecutive vertical lines with x1, x2, ....,
        xm-1 and along horizontal lines with y1, y2, ...., yn-1.
        Compute the minimal cost of breaking the whole chocolate into
        single squares.
        */

        int n = 4, m = 6; //SPOJ

        Integer [] costVer = {2, 1, 3, 1, 4}; // m-1
        Integer [] costHor = {4, 1, 2}; // n-1

        Arrays.sort(costVer, Collections.reverseOrder());
        Arrays.sort(costHor, Collections.reverseOrder());

        int h = 0, v = 0;
        int hp = 1, vp = 1;
        int cost = 0;

        while (h < costHor.length && v < costVer.length) {
            //vertical cost < hor cost
            if (costVer[v] <= costHor[h]) { //horizontal cut
                cost += (costHor[h]*vp);
                hp++;
                h++;
            } else {  //Vertical Cut
                cost += (costVer[v]*hp);
                vp++;
                v++;
            }
        }

        while (h < costHor.length) {
            cost += (costHor[h]*vp);
            hp++;
            h++;
        }

        while (v < costVer.length) {
            cost += (costVer[v]*hp);
            vp++;
            v++;
        }

        System.out.println("Min cost of cuts = " + cost);
    }

//    static class Job{
//        int deadline;
//        int profit;
//        int id; // 0(A), 1(B), 2(C),
//
//        public Job(int i, int d, int p) {
//            id = i;
//            deadline = d;
//            profit = p;
//        }
//    }
}