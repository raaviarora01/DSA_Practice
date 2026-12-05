/* Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 *
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.
 */

package Strings;

import java.util.Arrays;

public class ValidAnagram {
    
    // Brute Force Approach: Checks if the two strings are anagrams by sorting the characters of both strings and comparing them.
    // Time Complexity: O(n log n) - The method sorts the characters of both strings, which takes O(n log n) time, and then compares the sorted strings.
    // Space Complexity: O(n) - The method uses additional space to store the sorted characters of both strings.
    public boolean isAnagramBruteForce(String s, String t) {
        if(s.length() != t.length()) return false;

        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        Arrays.sort(sArr);
        Arrays.sort(tArr);

        return Arrays.equals(sArr, tArr);
    }
}