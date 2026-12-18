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
}
