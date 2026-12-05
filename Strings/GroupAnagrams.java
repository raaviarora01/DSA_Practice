/* Given an array of strings strs, group the anagrams together. You can return the answer in any order. */

package Strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GroupAnagrams {
    
    // Brute Force Approach: Group anagrams by comparing each string with every other string to check if they are anagrams.
    // Time Complexity: O(n^2 * k log k) where n is the number of strings and k is the maximum length of a string. This is because we are comparing each string with every other string and sorting the characters of each string to check for anagrams.
    // Space Complexity: O(n * k) where n is the number of strings and k is the maximum length of a string. This is because we are storing the grouped anagrams in a list of lists.
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();

        for(String s : strs){
            boolean found = false;

            for(List<String> group : result){
                if(isAnagram(s, group.get(0))){
                    group.add(s);
                    found = true;
                    break;
                }
            }

            if(!found){
                List<String> newGroup = new ArrayList<>();
                newGroup.add(s);
                result.add(newGroup);
            }
        }

        return result;
    }

    private static boolean isAnagram(String s, String t){
        if(s.length() != t.length()){
            return false;
        }

        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);
    }
}
