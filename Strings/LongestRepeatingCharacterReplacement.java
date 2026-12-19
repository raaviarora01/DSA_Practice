/*
You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

Return the length of the longest substring containing the same letter you can get after performing the above operations.
 */

package Strings;

public class LongestRepeatingCharacterReplacement {
    
    // Brute Force Approach: For each character in the string, check the longest substring that can be formed by replacing at most k characters.
    // Time Complexity: O(n^2) where n is the length of the given string. For each character, we are checking all characters to find the longest substring.
    // Space Complexity: O(26) as we are using a hash array of size 26 for each character in the string.
    public int characterReplacementBruteForce(String s, int k) {
        int n = s.length();
        int longest = 1;

        for(int i=0; i<n; i++){
            int max_freq = 0;
            int hash[] = new int[26];
            for(int j=i; j<n; j++){
                char ch = s.charAt(j);
                hash[ch - 'A']++;
                max_freq = Math.max(max_freq, hash[ch - 'A']);
                int changes = (j-i+1) - max_freq;
                if(changes <= k){
                    longest = Math.max(longest, j-i+1);
                } else {
                    break;
                }
            }
        }

        return longest;
    }
}
