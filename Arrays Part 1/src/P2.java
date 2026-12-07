/*
Question 2:
There is an integer array nums sorted in ascending order (with distinct values).
Prior to being passed to your function, nums is possibly rotated at an unknown
pivot index k (1 <= k < nums.length) such that the resulting array is [nums[k],
nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]] (0-indexed). For
example, [0,1,2,4,5,6,7] might be rotated at pivot index 3 and
become [4,5,6,7,0,1,2].

Given the array nums after the possible rotation and an integer target, return the
index of target if it is in nums, or -1 if it is not in nums.
You must write an algorithm with O(log n) runtime complexity.

Example 1:
Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 0
Output: 4
Example 2:
Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 3
Output: -1
*/

public class P2 {
    public static void main(String [] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
//        System.out.println(search(nums, target));
        System.out.println(search(nums, target));
    }
        // Function to search the target in the rotated sorted array
        public static int search(int[] nums, int target) {
            // Find the index of the minimum element
            int min = minSearch(nums);

            // Determine which side of the array to search
            if (nums[min] <= target && target <= nums[nums.length - 1]) {
                // Search in the right side (from min to end)
                return binarySearch(nums, min, nums.length - 1, target);
            } else {
                // Search in the left side (from start to min-1)
                return binarySearch(nums, 0, min - 1, target);
            }
        }

        // Binary search to find the target in the given boundary
        private static int binarySearch(int[] nums, int left, int right, int target) {
            int l = left;
            int r = right;

            while (l <= r) {
                int mid = l + (r - l) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] > target) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
            return -1; // Target not found
        }

        // Function to find the index of the smallest element
        private static int minSearch(int[] nums) {
            int left = 0;
            int right = nums.length - 1;

            while (left < right) {
                int mid = left + (right - left) / 2;

                if (mid > 0 && nums[mid - 1] > nums[mid]) {
                    return mid;
                } else if (nums[left] <= nums[mid] && nums[mid] > nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return left; // Left is the index of the smallest element
        }
    }