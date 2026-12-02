/* Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct. */

package Arrays;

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
}