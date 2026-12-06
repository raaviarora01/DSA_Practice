/* Given an integer array nums, find the subarray with the largest sum, and return its sum. */

package Arrays;

public class MaximumSubarraySumKadanesAlgo {
    // Brute Force approach: Check all possible subarrays and return the one with the largest sum.
    // Time Complexity: O(n^3), Space Complexity: O(1)
    public int maxSubArrayBruteForceApproach(int[] nums) {
        int max = Integer.MIN_VALUE;
 
        for(int i=0; i<nums.length; i++){
            for(int j=i; j<nums.length; j++){
                int sum = 0;
                for(int k=i; k<=j; k++){
                    sum += nums[k];
                }
 
                max = Math.max(sum, max);
            }
        }
 
        return max;
    }
 
    // Better approach: Check all possible subarrays and return the one with the largest sum.
    // Time Complexity: O(n^2), Space Complexity: O(1)
    public int maxSubArrayBetter(int[] nums) {
        int max = Integer.MIN_VALUE;
 
        for(int i=0; i<nums.length; i++){
            int sum = 0;
            for(int j=i; j<nums.length; j++){
                sum += nums[j];
                max = Math.max(sum, max);
            }
        }
 
        return max;
    }

    // Better Approach 2: Use prefix sum array to calculate the sum of subarrays and return the one with the largest sum.
    // Time Complexity: O(n^2), Space Complexity: O(n) 
    public int maxSubArray(int[] nums) {
        int  n = nums.length;
        int prefix[] = new int[n+1];
        
        for(int i=0; i<n; i++){
            prefix[i+1] = nums[i] + prefix[i];
        }

        int maxSum = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            for(int j=i; j<nums.length; j++){
                maxSum = Math.max(maxSum, prefix[j+1] - prefix[i]);
            }
        }

        return maxSum;
    }
 
    // Optimal approach: Kadane's Algorithm. Use a variable to keep track of the current subarray sum and update the maximum sum accordingly.
    // Time Complexity: O(n), Space Complexity: O(1)
    public int maxSubArrayOptimal(int[] nums) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0; i<nums.length; i++){
            sum = sum + nums[i];
 
            max = Math.max(max, sum);
 
            if(sum < 0) sum = 0;
        }
 
        return max;
    }

    // Optimal approach 2: Optimized Prefix Sum. Use a variable to keep track of the minimum prefix sum seen so far and update the maximum sum accordingly.
    // Time Complexity: O(n), Space Complexity: O(1)
    public int maxSubArrayOptimizedPrefixSum(int[] nums) {
        int minPrefix = 0;
        int prefixSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<nums.length; i++){
            prefixSum += nums[i];

            maxSum = Math.max(maxSum, prefixSum - minPrefix);

            minPrefix = Math.min(prefixSum, minPrefix);
        }

        return maxSum;
    }
}
