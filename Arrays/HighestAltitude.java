/* There is a biker going on a road trip. The road trip consists of n + 1 points at various altitudes. The biker starts his trip on point 0 with altitude equal 0.

You are given an integer array gain of length n where gain[i] is the net gain in altitude between points i​​​​​​ and i + 1 for all (0 <= i < n). Return the highest altitude of a point. */

package Arrays;

public class HighestAltitude {
    
    // Brute Force Approach: Iterate through the gain array and for each element, calculate the altitude at that point by adding the gain to the previous altitude. Keep track of the highest altitude found so far.
    // Time Complexity: O(n) since we are iterating through the gain array once.
    // Space Complexity: O(n) since we are using an additional array to store the altitudes at each point.
    public int largestAltitudeBruteForce(int[] gain) {
        int[] altitudes = new int[gain.length + 1];

        for(int i=0; i<gain.length; i++){
            altitudes[i+1] = altitudes[i] + gain[i];
        }

        int highest = Integer.MIN_VALUE;
        for(int i=0; i<altitudes.length; i++){
            highest = Math.max(highest, altitudes[i]);
        }

        return highest;
    }

    // Optimal Approach: Iterate through the gain array and for each element, calculate the altitude at that point by adding the gain to the previous altitude. Keep track of the highest altitude found so far without using an additional array.
    // Time Complexity: O(n) since we are iterating through the gain array once.
    // Space Complexity: O(1) since we are using a constant amount of space to store the highest altitude and the current altitude.
    public int largestAltitudeOptimal(int[] gain) {
        int maxAltitude = 0;
        int currentAltitude = 0;

        for (int i = 0; i < gain.length; i++) {
            currentAltitude += gain[i];
            maxAltitude = Math.max(maxAltitude, currentAltitude);
        }

        return maxAltitude;
    }
}
