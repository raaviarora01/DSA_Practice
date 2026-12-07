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

    // Optimal Approach: Uses two pointers to find the two lines that form the container with the most water. The left pointer starts at the beginning of the array and the right pointer starts at the end of the array. If the height of the left line is less than the height of the right line, move the left pointer to the right. If the height of the right line is less than or equal to the height of the left line, move the right pointer to the left. Calculate the area at each step and keep track of the maximum area found.
    // Time Complexity: O(n) - The method iterates over input array once.
    // Space Complexity: O(1) - The method uses a constant amount of space for variables to store the result.
    public int maxAreaOptimal(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n - 1;
        int maxArea = 0;

        while (left < right) {
            int currentArea = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, currentArea);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

}
