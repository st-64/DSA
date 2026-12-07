import java.util.Arrays;
public class P7 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7, 1, 3, 4};
        Arrays.sort(nums1);
        int k1 = solution.removeDuplicates(nums1);
        System.out.println("k = " + k1);
        System.out.print("Updated nums1: ");
        for (int i = 0; i < k1; i++) {
            System.out.print(nums1[i] + " ");
        }
    }
}


class Solution {
    public int removeDuplicates(int[] nums) {
        // Edge case: if the array is empty, return 0
        if (nums == null || nums.length == 0) {
            return 0;
        }
        // Initialize the slow pointer
        int slow = 1;
        // Iterate through the array starting from index 1
        for (int fast = 1; fast < nums.length; fast++) {
            // If the current element is different from the previous one, it's unique
            if (nums[fast] != nums[fast - 1]) {
                // Move the unique element to the slow pointer position
                nums[slow] = nums[fast];
                slow++; // Increment the slow pointer to the next position
            }
        }
        // Return the number of unique elements
        return slow;
    }
}