/* Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's. */

package Arrays;

public class MaxConsecutiveOnesIII {

    // Brute Force Approach: Iterate through the array and check all possible sub-arrays to find the ones that contain at most k 0's.
    // Time Complexity: O(n^2) - The method iterates over input array twice.
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the count and max values
    public int longestOnesBruteForce(int[] nums, int k) {
        int max = 0;

        for(int i=0; i<nums.length; i++){
            int count = 0;
            int zeroCount = 0;

            for(int j=i; j<nums.length; j++){
                if(nums[j] == 0){
                    zeroCount++;
                }

                if(zeroCount > k){
                    break;
                }

                count++;
            }
            max = Math.max(max, count);
        }
        return max;
    }

    // Better Approach: Use sliding window technique to find the maximum number of consecutive 1's in the array if you can flip at most k 0's.
    // Time Complexity: O(n) amortized - The method iterates over input array once.
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the count and max values
    public int longestOnesSlidingWindow(int[] nums, int k) {
        int max = 0;
        int left = 0;
        int zeroCount = 0;

        for(int right=0; right<nums.length; right++){
            if(nums[right] == 0){
                zeroCount++;
            }

            while(zeroCount > k){
                if(nums[left] == 0){
                    zeroCount--;
                }
                left++;
            }

            max = Math.max(max, right - left + 1);
        }
        return max;
    }

    // Optimal Approach: Use sliding window technique to find the maximum number of consecutive 1's in the array if you can flip at most k 0's. This approach is similar to the better approach but uses a different way to count the number of 0's in the current window.
    // Time Complexity: O(n) amortized - The method iterates over input array once.
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the count and max values
    public int longestOnesOptimal(int[] nums, int k) {
        int max = 0;
        int left = 0;
        int zeroes = 0; 

        for(int right=0; right<nums.length; right++){
            if(nums[right] == 0){
                zeroes++;
            }

            if(zeroes > k){
                if(nums[left] == 0) zeroes--;
                left++;
            }
            
            if(zeroes <= k){
                max = Math.max(max, right - left + 1);
            }
        }
        
        return max;
    }
}
