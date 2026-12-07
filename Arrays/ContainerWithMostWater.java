/* You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]).

Find two lines that together with the x-axis form a container, such that the container contains the most water.

Return the maximum amount of water a container can store.

Notice that you may not slant the container. */

package Arrays;

public class ContainerWithMostWater {

    // Brute Force Approach: Iterates through the array and checks all possible pairs to find the two lines that form the container with the most water.
    // Time Complexity: O(n^2) - The method iterates over input array twice
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the result
    public int maxArea(int[] height) {
        int n = height.length;

        int area = 0;
        int result = 0;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                area = (j-i) * Math.min(height[j], height[i]);
                result = Math.max(result, area);
            }
        }

        return result;
    }

}
