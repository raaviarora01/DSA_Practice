/*
Given an array of integers arr[], find the contiguous subarray with the maximum sum that contains only non-negative numbers.

If multiple subarrays have the same maximum sum return the one with longest length.
If there is still a tie, return the subarray with the smallest starting index.
If the array contains only negative numbers, return -1.
 */

package Arrays;

import java.util.ArrayList;

public class PrintSubarrayWithMaximumSubarraySumOfNonNegatives {

    // Print the subarray with the largest sum of non-negative numbers.
    // Use a variable to keep track of the current subarray sum and update the maximum sum accordingly.
    // Also, keep track of the start and end indices of the subarray while calculating the maximum sum.
    // Also, keep track of the length of the subarray and update the maximum length accordingly.
    // Time Complexity: O(n), Space Complexity: O(1)
    public ArrayList<Integer> findSubarray(int arr[]) {
        ArrayList<Integer> result = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int index = 0;
        int left = -1;
        int right = -1;

        for(int i=0; i<arr.length; i++) {
            if(arr[i] < 0){
                sum = 0;
                continue;
            }
            
            if(sum == 0) index = i;
            sum += arr[i];

            int currLength = i - index + 1;
            int maxLength = right - left + 1;
            
            if(sum > max || (sum == max && currLength > maxLength)){
                max = sum;
                left = index;
                right = i;
            }

            if(sum < 0) sum = 0;
        }

        if (left == -1) {
            result.add(-1);
            return result;
        }
                
        for(int i = left; i<= right; i++){
            result.add(arr[i]);
        }
        
        return result;
    }
}
