/* Given an array of strings strs, group the anagrams together. You can return the answer in any order. */

package Strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    // Better Approach: Group anagrams by sorting the characters of each string and using a HashMap to group them.
    // Time Complexity: O(n * k log k) where n is the number of strings and k is the maximum length of a string. This is because we are sorting the characters of each string to check for anagrams.
    // Space Complexity: O(n * k) where n is the number of strings and k is the maximum length of a string. This is because we are storing the grouped anagrams in a HashMap.
    public List<List<String>> groupAnagramsBetter(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    // Optimal Approach: Group anagrams by counting the frequency of each character in the string and using a HashMap to group them.
    // Time Complexity: O(n * k) where n is the number of strings and k is the maximum length of a string. This is because we are counting the frequency of each character in the string to check for anagrams.
    // Space Complexity: O(n * k) where n is the number of strings and k is the maximum length of a string. This is because we are storing the grouped anagrams in a HashMap.
    public List<List<String>> groupAnagramsOptimal(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            int[] count = new int[26];

            for(char c : s.toCharArray()){
                count[c - 'a']++;
            }

            String key = Arrays.toString(count);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }
}
