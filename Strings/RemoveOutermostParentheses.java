/*
A valid parentheses string is either empty "", "(" + A + ")", or A + B, where A and B are valid parentheses strings, and + represents string concatenation.

For example, "", "()", "(())()", and "(()(()))" are all valid parentheses strings.
A valid parentheses string s is primitive if it is nonempty, and there does not exist a way to split it into s = A + B, with A and B nonempty valid parentheses strings.

Given a valid parentheses string s, consider its primitive decomposition: s = P1 + P2 + ... + Pk, where Pi are primitive valid parentheses strings.

Return s after removing the outermost parentheses of every primitive string in the primitive decomposition of s.
 */

package Strings;

public class RemoveOutermostParentheses {
    
    // Approach: Use a counter to keep track of the depth of the parentheses. When we encounter an opening parenthesis, we increment the depth. When we encounter a closing parenthesis, we decrement the depth. We only add the parentheses to the result if the depth is greater than 1.
    // Time Complexity: O(n) - The method iterates through the input string once, where n is the length of the string.
    // Space Complexity: O(n) - The method uses a StringBuilder to store the result, which in the worst case can store all the characters in the input string.
    public String removeOuterParentheses(String s) {
        StringBuilder sb = new StringBuilder();
        int depth = 0;

        for(char ch : s.toCharArray()){
            if(ch == '('){
                if(depth > 0) {
                    sb.append(ch);
                }
                depth++;
            } else {
                depth--;
                if(depth > 0) {
                    sb.append(ch);
                }
            }
        }

        return sb.toString();
    }
}
