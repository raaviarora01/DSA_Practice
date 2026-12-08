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

    // Better Approach: Use Prefix Sum to calculate the sum of each subarray of length k in O(1) time after an initial O(n) preprocessing step.
    // Time Complexity: O(n) since we are iterating through the array once to calculate the prefix sum and then iterating through the array again to find the maximum sum of subarrays of length k.
    // Space Complexity: O(n) since we are using an additional array to store the prefix sums.
    public double findMaxAverageBetter(int[] nums, int k) {
        int n = nums.length;
        int[] prefixSum = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i <= n - k; i++) {
            int sum = prefixSum[i + k] - prefixSum[i];
            maxSum = Math.max(maxSum, sum);
        }

        return (double) maxSum / k;
    }

    // Optimal Approach: Use Sliding Window technique to calculate the sum of each subarray of length k in O(1) time after an initial O(k) preprocessing step.
    // Time Complexity: O(n) since we are iterating through the array once to calculate the sum of the first subarray of length k and then iterating through the array again to find the maximum sum of subarrays of length k.
    // Space Complexity: O(1) since we are using a constant amount of space to store the maximum sum and the current sum.
    public double findMaxAverageOptimal(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxSum = sum;

        for (int i = k; i < n; i++) {
            sum += nums[i] - nums[i - k];
            maxSum = Math.max(maxSum, sum);
        }

        return (double) maxSum / k;
    }
}
