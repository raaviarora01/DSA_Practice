/*
You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

Return the length of the longest substring containing the same letter you can get after performing the above operations.
 */

package Strings;

public class LongestRepeatingCharacterReplacement {
    
    // Brute Force Approach: For each character in the string, check the longest substring that can be formed by replacing at most k characters.
    // Time Complexity: O(n^2) where n is the length of the given string. For each character, we are checking all characters to find the longest substring.
    // Space Complexity: O(26) = O(1) as we are using a hash array of size 26 for each character in the string.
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

    // Better Approach: Use a sliding window to find the longest substring that can be formed by replacing at most k characters.
    // Time Complexity: O(n + n) * 26 where n is the length of the given string. We are iterating through the string twice and for each character, we are checking the hash array of size 26.
    // Space Complexity: O(26) = O(1) as we are using a hash array of size 26 for each character in the string.
    public int characterReplacementOptimal(String s, int k) {
        int n = s.length();
        int longest = 0;
        int max_freq = 0;
        int left = 0;
        int right = 0;

        int hash[] = new int[26];

        while(right < n){
            char ch = s.charAt(right);
            hash[ch - 'A']++;
            max_freq = Math.max(max_freq, hash[ch - 'A']);
            while((right-left+1) - max_freq > k){
                hash[s.charAt(left) - 'A']--;
                max_freq = 0;
                for(int i=0; i<hash.length; i++){
                    max_freq = Math.max(max_freq, hash[i]);
                }
                left++;
            }

            longest = Math.max(longest, right-left+1);
            right++;
        }

        return longest;
    }   

    // Optimal Approach 2: Use a sliding window to find the longest substring that can be formed by replacing at most k characters. This approach is similar to the better approach but uses a different way to count the maximum frequency of characters in the current window.
    // Time Complexity: O(n) where n is the length of the given string. We are iterating through the string once and for each character, we are checking the hash array of size 26.
    // Space Complexity: O(26) = O(1) as we are using a hash array of size 26 for each character in the string.
    public int characterReplacementOptimalApproach2(String s, int k) {
        int n = s.length();
        int longest = 0;
        int max_freq = 0;
        int left = 0;
        int right = 0;

        int hash[] = new int[26];

        while(right < n){
            char ch = s.charAt(right);
            hash[ch - 'A']++;
            max_freq = Math.max(max_freq, hash[ch - 'A']);
            if((right-left+1) - max_freq > k){
                hash[s.charAt(left) - 'A']--;
                left++;
            }

            longest = Math.max(longest, right-left+1);
            right++;
        }

        return longest;
    }
}
