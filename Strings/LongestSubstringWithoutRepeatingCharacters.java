/* Given a string s, find the length of the longest substring without duplicate characters.
Constraints:
0 <= s.length <= 105
s consists of English letters, digits, symbols and spaces. */

package Strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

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

    // Better Approach: Use a HashSet to store the characters in the substring and use two pointers to keep track of the start and end of the substring. If a character has appeared before, move the start pointer to the right until the character is removed from the substring.
    // Time Complexity: O(n) amortized since we are iterating through the string and even though we are using nested loops, the inner loop will not run for all characters in the string. The start pointer will only move to the right when a duplicate character is found, and it will not move back to the left. Therefore, each character will be processed at most twice, leading to an overall time complexity of O(n).
    // Space Complexity: O(min(m, n)) where m is the size of the character set and n is the length of the string.
    public int lengthOfLongestSubstringBetterHashSet(String s) {
        Set<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0;

        for(int right=0; right<s.length(); right++){
            char ch = s.charAt(right);

            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    // Better Approach 2: Use a boolean array to store the characters in the substring and use two pointers to keep track of the start and end of the substring. If a character has appeared before, move the start pointer to the right until the character is removed from the substring.
    // Time Complexity: O(n) amortized since we are iterating through the string and even though we are using nested loops, the inner loop will not run for all characters in the string. The start pointer will only move to the right when a duplicate character is found, and it will not move back to the left. Therefore, each character will be processed at most twice, leading to an overall time complexity of O(n).
    // Space Complexity: O(128) = O(1) since we are using a constant amount of space to store the maximum length and the visited array.
    public int lengthOfLongestSubstringBetterBooleanArray(String s) {
        boolean visited[] = new boolean[128];
        int maxLength = 0;
        int start = 0;

        for(int end=0; end<s.length(); end++){
            char ch = s.charAt(end);
            while(visited[ch]){
                visited[s.charAt(start)] = false;
                start++;
            }

            visited[ch] = true;
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }

    // Optimal Approach: Use a HashMap to store the characters in the substring and their indices. If a character has appeared before, move the start pointer to the right of the last occurrence of the character.
    // Time Complexity: O(n) since we are iterating through the string once.
    // Space Complexity: O(min(m, n)) where m is the size of the character set and n is the length of the string.
    public int lengthOfLongestSubstringOptimal(String s) {
        int maxLength = 0;
        int start = 0;
        Map<Character, Integer> map = new HashMap<>();

        for(int end=0; end<s.length(); end++){
            char ch = s.charAt(end);
            if(map.containsKey(ch)){
                start = Math.max(start, map.get(ch) + 1);
            }

            map.put(ch, end);
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }
}
