import java.util.*;

public class ArraysCC {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] marks = new int[50];
//        int[] numbers = {1, 2, 3};
//        String[] fruits = {"apple", "mango", "walnut", "pineapple", "coconut", "jack-fruits"};

//        int[] marks = new int[50];

//        System.out.println("length of array= " + marks.length);
        //Inputs in arrays
//        marks[0] = sc.nextInt(); //phy
//        marks[1] = sc.nextInt(); //chem
//        marks[2] = sc.nextInt(); //math
//        System.out.println("phy: " + marks[0]);
//        System.out.println("chem: " + marks[1]);
//        System.out.println("math: " + marks[2]);

        //Updated marks of math
//        marks[2] = 100;
//        marks[2] = marks[2] +1;
//        System.out.println("math: " + marks[2]);

//        float percentage = (float) (marks[0] + marks[1] + marks[2]) / (300) * 100;
//        System.out.println("percentage = " + percentage + "%");


        //Arrays as Function Arguments
//        int[] marks = {97, 98, 99};
//        int nonChangeable = 5;
//        //original marks
//        System.out.println("Original marks");
//        for (int i = 0; i < marks.length; i++) {
//            System.out.println(marks[i]);
//        }
//
//        //updated marks
//        update(marks, nonChangeable);
//        System.out.println("nonChangeable = " + nonChangeable);
//        //print our marks
//        System.out.println("Updated marks");
//        for (int i = 0; i < marks.length; i++) {
//            System.out.println(marks[i]);
//        }

        //Linear Search
//        int[] numbers = {2, 4, 6, 8, 10, 12, 14, 16};
//        int key = 10;
//        int index = LinearSearch(numbers, key);
//
//        if (index == -1) {
//            System.out.println("NOT FOUND");
//        } else {
//            System.out.println("Key is at index : " + index);
//        }

        //Practice Question of Linear Search
//        String[] menu = {"Chicken Curry", "Burger", "Pizza", "Momo's", "Frooti", "Coco cola", "Samosa"};
//        String key = "Momo's";
//        int index = CanteenMenu(menu, key);
//
//        if (index == -1) {
//            System.out.println("NOT FOUND");
//        } else {
//            System.out.println("Key is at index : " + index);
//        }

        //Largest
//        int[] numbers = {1, 2, 6, 3, 5};
//        System.out.println("Largest value is : " + getLargest(numbers));

        //Binary Search
//        int[] numbers = {2, 4, 6, 8, 10, 12, 14};
//        int [] numbers = {10, 8, 4, 16, 15, 6, 5};
//        int key = 10;
//        System.out.println(binarySearch(numbers, key));
//        System.out.println(numbers.length);

//        reverse an array
//        int[] number = {2, 4, 6, 8, 10};
//        reverseAnArray(number);
//
//        for (int i = 0; i < number.length; i++) {
//            System.out.print(number[i] + " ");
//        }
//        System.out.println();

        //Pairs in an array
//        int [] numbers = {2, 4, 6, 8, 10};
//        printPairs(numbers);

        //Print Sub-arrays
//        int [] numbers = {2, 4, 6, 8, 10};
//        printSubarrays(numbers);

        //Brute force
//        int [] numbers = {1, -2, 6, -1, 3};
//        int [] numbers = {1, 2, 3, 4};
//        maxSubarraySum(numbers);
//        System.out.println(numbers.length);

        //Total Pairs formula = n(n-1)/2 (AP)
//        int n = 5;
//        int n_m_one = n-1;
//        int ap = n*n_m_one/2;
//        System.out.print(ap);

        //Maximum subarray sum in Prefix Method
//        int [] numbers = {1, -2, 6, -1, 3};
//        int [] numbers = {-1, -2, -3};
//        int [] numbers = {2, 4, 6, 8};
//        maxSubarraySum_PrefixT(numbers);

        //Kadanes Algorithm
//        int[] numbers = {-2, -3, 4, -1, -2, 1, 5, -3};
//        int [] numbers = {-1, -2, -3, -4};
//        int [] numbers = {2, 4, 6, 8};
//        int [] numbers = {1, -2, 6, -1, 3};
//        kadanes(numbers);

        //Trapping Rainwater
//        int[] height = {4, 2, 0, 6, 3, 2, 5};
//        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
//        System.out.println(trappedRainwater(height));

        //Buy and Sell Stocks
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.print("Maximum Profit is: " + buyAndSellStocks(prices));

    }



    //Arrays as Function Arguments
    public static void update(int[] marks, int nonChangeable) {
        nonChangeable = 10;
        for (int i = 0; i < marks.length; i++) {
            marks[i] = marks[i] + 1;
        }
    }

    //Linear Search
    public static int LinearSearch(int[] numbers, int key) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int CanteenMenu(String[] menu, String key) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }

    //Largest Numbers
    public static int getLargest (int[] numbers) {
        int largest = Integer.MIN_VALUE; // -infinity
        int smallest = Integer.MAX_VALUE; // +infinity

        for (int i = 0; i < numbers.length; i++) {
            if (largest < numbers[i]) {
                largest = numbers[i];
            }

            if (smallest > numbers[i]) {
                smallest = numbers[i];
            }
        }
        System.out.println("Smallest value is : " + smallest);
        return largest;
    }

    //Binary Search
    public static int binarySearch(int[] numbers, int key) {
        int start = 0;
        int end = numbers.length-1;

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

//    Reverse of an array
    public static void reverseAnArray(int[] number) {
        int start = 0, end= number.length-1;
        while (start != end) {

            //swap
            int temp = number[end];
            number[end] = number[start];
            number[start] = temp;

            start++;
            end--;
        }
    }

    //Pairs in an array
    public static void printPairs(int [] numbers) {
        int tp = 0;
        for (int i = 0; i < numbers.length; i++) {
            int curr = numbers[i]; // 2, 4, 6, 8, 10
            for (int j = i+1; j < numbers.length; j++) {
                System.out.print("(" + curr + "," + numbers[j] + ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("total pairs: " + tp);
    }
    
    //Print Sub-arrays
    public static void printSubarrays(int[] numbers) {
        int ts = 0;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i; j < numbers.length; j++) {
                for (int k = i; k <= j; k++) { //print
                    System.out.print(numbers[k]+ " "); // subarrays
                    ts++;
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total Subarrays: "+ ts);
    }


    //Maximum subarray sum
    //Brute Force
    public static void maxSubarraySum(int[] numbers) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i; j < numbers.length; j++) {
                currSum = 0;
                for (int k = i; k <= j; k++) { //print
                    currSum += numbers[k]; // subarrays
                }
                System.out.print(currSum + " ");
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
//                maxSum = Math.min(maxSum, currSum);
            }
            System.out.println();
        }
        System.out.println("max sum = " + maxSum);
    }


    //Maximum subarray sum in Prefix Method
    public static void maxSubarraySum_PrefixT(int[] numbers) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int[] preFix = new int[numbers.length];

        preFix[0] = numbers[0];
        //calculate prefix array
        for (int i = 1; i < numbers.length; i++) {
            preFix[i] = preFix[i-1] + numbers[i];
        }

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i; j < numbers.length; j++) {
                currSum = i == 0 ? preFix[j] : preFix[j] - preFix[i-1];
                System.out.println(currSum);
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
            System.out.println();
        }
        System.out.println("max sum = " + maxSum);
    }

    // Kadane's Algorithm
    public static void kadanes (int[] numbers) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for (int i = 0; i < numbers.length; i++) {
            cs += numbers[i];
            if (cs < 0) {
                cs = 0;
            }
            System.out.println(cs);
            ms = Math.max(cs, ms);
        }
        System.out.println("our max subarray sum is : " + ms);
    }

    //Trapping RainWater
    public static int trappedRainwater(int[] height) {
        int n = height.length;
        //calculate left max boundary - array
        int[] leftMax = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }

        //calculate right max boundary - array
        int[] rightMax = new int[n];
        rightMax[n-1] = height[n-1];
        for (int i = n-2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }

        int trappedWater = 0;
        //loop
        for (int i = 0; i < n; i++) {
            //waterLevel = min(leftMax bound, rightMax bound)
            int waterLevel = Math.min(leftMax[i], rightMax[i]);

            //trapped water = waterLevel - height[i]
            trappedWater += waterLevel - height[i];
        }

        return trappedWater;
    }

    //Buy and Sell stocks
    public static int buyAndSellStocks(int[] prices) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (buyPrice < prices[i]) { //profit
                int profit = prices[i] - buyPrice; //today's profit
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }
}