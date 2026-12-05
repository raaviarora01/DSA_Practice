/* Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct. */

package Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate{

    /* Brute Force Approach: Checks if the array contains any duplicates by comparing each element with every other element.
     * Time Complexity: O(n^2) - The method uses nested loops to compare each element with every other element.
     * Space Complexity: O(1) - The method uses a constant amount of space for variables.
     */
    public boolean containsDuplicateBruteForce(int[] nums) {
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }

    /* Better Approach: Checks if the array contains any duplicates by sorting the array and comparing adjacent elements.
     * Time Complexity: O(n log n) - The method sorts the input array, which takes O(n log n) time, and then iterates through the sorted array once.
     * Space Complexity: O(1) - The method uses a constant amount of space for variables.
     */
    public boolean containsDuplicateBetter(int[] nums) {
        Arrays.sort(nums);
        for(int i=0; i<nums.length-1; i++){
            if(nums[i] == nums[i+1]){
                return true;
            }
        }
        return false;
    }

    /* Optimal Approach: Checks if the array contains any duplicates using a HashSet to track seen elements.
     * Time Complexity: O(n) - The method iterates through the input array once, and each insertion/check in the HashSet takes O(1) time on average.
     * Space Complexity: O(n) - The method uses additional space for the HashSet to store seen elements.
     */
    public boolean containsDuplicateOptimal(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int num : nums){
            if(!set.add(num)){
                return true;
            }
        }

        return false;
    }
}