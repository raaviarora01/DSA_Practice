/* 
You are given a 1-indexed array of integers numbers that is already sorted in non-decreasing order.

Find two numbers such that they add up to a specific target number. Let these two numbers be numbers[index1] and numbers[index2] where 1 <= index1 < index2 <= numbers.length.

Return the indices of the two numbers index1 and index2 as an integer array [index1, index2] of length 2.

The tests are generated such that there is exactly one solution. You may not use the same element twice.

Your solution must use only constant extra space.
 */

package Arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSumII {

    // Brute Force Approach: Iterates through the array and checks all possible pairs to find the two numbers that add up to target.
    // Time Complexity: O(n^2) - The method iterates over input array twice
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the result
    public int[] twoSumBruteForceApproach(int[] nums, int target) {
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    // Better Approach: Uses a HashMap to store the numbers and their indices. For each number, check if the complement (target - number) exists in the HashMap. If it does, return the indices of the two numbers.
    // Time Complexity: O(n) - The method iterates over input array once.
    // Space Complexity: O(n) - The method uses a HashMap to store the numbers and their indices, which can take up to n space in the worst case.
    public int[] twoSumOptimalApproach(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    // Optimal Approach: Uses two pointers to find the two numbers that add up to target. The left pointer starts at the beginning of the array and the right pointer starts at the end of the array. If the sum of the two numbers is less than target, move the left pointer to the right. If the sum is greater than target, move the right pointer to the left. If the sum is equal to target, return the indices of the two numbers.
    // Time Complexity: O(n) - The method iterates over input array once.
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the result
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;

        int left = 0;
        int right = n-1;
        while(left < right){
            int sum = numbers[left] + numbers[right];
            if(sum == target){
                return new int[]{left+1, right+1};
            } else if (sum < target){
                left ++;
            } else {
                right --;
            }
        }

        return new int[] {-1, -1};
    }
    
}
