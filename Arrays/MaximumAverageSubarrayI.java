/* You are given an integer array nums consisting of n elements, and an integer k.
Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10-5 will be accepted. */

package Arrays;

public class MaximumAverageSubarrayI {

    // Brute Force Approach: Iterate through the array and for each subarray of length k, calculate the sum and keep track of the maximum sum found. Finally, return the maximum sum divided by k to get the maximum average.
    // Time Complexity: O(n*k) since we are iterating through the array and for each subarray of length k, we are calculating the sum which takes O(k) time.
    // Space Complexity: O(1) since we are using a constant amount of space to store the maximum sum and the current sum.
    public double findMaxAverage(int[] nums, int k) {
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i <= nums.length - k; i++) {
            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum += nums[j];
            }

            maxSum = Math.max(maxSum, sum);
        }

        return (double) maxSum / k;
    }
}
