/* Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead. */

package Arrays;

public class MinimumSizeSubarraySum {
 
    // Brute Force Approach: Iterate through the array and for each subarray, calculate the sum and keep track of the minimum length found. Finally, return the minimum length.
    // Time Complexity: O(n^2) since we are iterating through the array and for each subarray, we are calculating the sum which takes O(n) time.
    // Space Complexity: O(1) since we are using a constant amount of space to store the minimum length and the current sum.
    public int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum >= target) {
                    minLength = Math.min(minLength, j - i + 1);
                    break;
                }
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    // Optimal Approach: Use Sliding Window technique to calculate the sum of each subarray in O(1) time after an initial O(n) preprocessing step.
    // Time Complexity: O(n) since we are iterating through the array once to calculate the sum of the subarrays.
    // Space Complexity: O(1) since we are using a constant amount of space to store the minimum length and the current sum.
    public int minSubArrayLenOptimal(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;
        int sum = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while (sum >= target) {
                minLength = Math.min(minLength, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}