public class Main {
    public static void main(String[] args) {
        int []nums = {14, 21, 31, 14, 21, 31};
        System.out.print("Second Largest no: " + secondLargest(nums));

    }
    public static int secondLargest(int[] arr) {
        // Handle edge case where array has less than two elements
        if (arr.length < 2) {
            return -1; // No second largest number exists
        }

        // Step 1: Initialize variables for max and second max
        int maxVal = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        // Step 2: Find the largest element and second largest element
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxVal) {
                secondMax = maxVal;  // Update second max before updating max
                maxVal = arr[i];     // Update max to the new largest element
            } else if (arr[i] > secondMax && arr[i] < maxVal) {
                secondMax = arr[i];  // Update second max only if it's smaller than maxVal
            }
        }

        // If secondMax is still Integer.MIN_VALUE, it means there's no valid second largest
        return (secondMax == Integer.MIN_VALUE) ? -1 : secondMax;
    }

}