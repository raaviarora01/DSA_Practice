/* Given a string s, find the length of the longest substring without duplicate characters.
Constraints:
0 <= s.length <= 105
s consists of English letters, digits, symbols and spaces. */

package Strings;

import java.util.Arrays;

public class LongestSubstringWithoutRepeatingCharacters {
    
    // Brute Force Approach: Iterate through the string and for each character, check if it has appeared before in the substring. If it has, break the loop and update the maximum length found so far.
    // Time Complexity: O(n^2 * 128) = O(n^2) since we are iterating through the string and for each character, we are checking if it has appeared before in the substring which takes O(n) time. O(128) is the time taken to implement Array.fill() method to reset the visited array for each character.
    // Space Complexity: O(128) = O(1) since we are using a constant amount of space to store the maximum length and the visited array.
    public int lengthOfLongestSubstring(String s) {
        boolean visited[] = new boolean[128];
        int maxLength = 0;

        for(int i=0; i<s.length(); i++){
            Arrays.fill(visited, false);
            for(int j=i; j<s.length(); j++){
                char ch = s.charAt(j);
                if(visited[ch]){
                    break;
                }

                visited[ch] = true;
                maxLength = Math.max(maxLength, j - i + 1);
            }
        }

        return maxLength;
    }
}
