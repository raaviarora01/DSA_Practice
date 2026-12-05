/* Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 *
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.
 */

package Strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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

    // Better Approach: HashMap to count the frequency of each character in both strings and compare the counts.
    // Time Complexity: O(n) - The method iterates through both strings once, where n is the length of the strings.
    // Space Complexity: O(n) - The method uses additional space for the HashMap to store the character counts.
    public boolean isAnagramBetter(String s, String t) {
        if(s.length() != t.length()) return false;

        Map<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : t.toCharArray()){
            if(!map.containsKey(ch) || map.get(ch) == 0){
                return false;
            }

            map.put(ch, map.get(ch) - 1);
        }

        return true;
    }
}