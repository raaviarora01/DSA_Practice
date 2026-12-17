/*
Given an integer array nums and an integer k, return true if nums has a good subarray or false otherwise.

A good subarray is a subarray where:

its length is at least two, and
the sum of the elements of the subarray is a multiple of k.
Note that:

A subarray is a contiguous part of the array.
An integer x is a multiple of k if there exists an integer n such that x = n * k. 0 is always a multiple of k.
 */

package Arrays;

public class ContinuousSubarraySum {
    
    // Brute Force Approach: Iterate through the array and check all possible sub-arrays to find the ones that sum to a multiple of k.
    // Time Complexity: O(n^2) - The method iterates over input array twice.
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the result
    public boolean checkSubarraySumBruteForce(int[] nums, int k) {
        if(nums.length < 2) return false;

        for(int i=0; i<nums.length; i++){
            int sum = 0;
            for(int j=i; j<nums.length; j++){
                sum += nums[j];

                if (j - i + 1 >= 2) {
                    if (k == 0 && sum == 0) {
                        return true;
                    }

                    if (k != 0 && sum % k == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
