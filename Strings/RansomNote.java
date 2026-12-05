/* Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

Each letter in magazine can only be used once in ransomNote. */

package Strings;

import java.util.HashMap;
import java.util.Map;

public class RansomNote {

    // Brute Force Approach: Use a HashMap to count the frequency of each character in magazine, then iterate through ransomNote to check if each character can be constructed from magazine.
    // Time Complexity: O(n + m) where n is the length of ransomNote and m is the length of magazine.
    // Space Complexity: O(k) where k is the number of unique characters in magazine.
    public boolean canConstruct(String ransomNote, String magazine) {
        
        Map<Character, Integer> map = new HashMap<>();

        for(char ch : magazine.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : ransomNote.toCharArray()){
            if(!map.containsKey(ch) || map.get(ch) == 0){
                return false;
            }

            map.put(ch, map.get(ch)-1);
        }

        return true;
    }

    // Optimal Approach: Use an array of size 26 to count the frequency of each character in magazine, then iterate through ransomNote to check if each character can be constructed from magazine.
    // Time Complexity: O(n + m) where n is the length of ransomNote and m is the length of magazine.
    // Space Complexity: O(1) since we are using a fixed size array of 26 for lowercase English letters.
    public boolean canConstructOptimal(String ransomNote, String magazine) {
        int[] count = new int[26];

        for(char ch : magazine.toCharArray()){
            count[ch - 'a']++;
        }

        for(char ch : ransomNote.toCharArray()){
            if(count[ch - 'a'] == 0){
                return false;
            }

            count[ch - 'a']--;
        }

        return true;
    }
    
}
