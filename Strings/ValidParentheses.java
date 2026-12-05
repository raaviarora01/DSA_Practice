/*
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.
*/

package Strings;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParentheses {

    // Approach: Use a stack(LIFO) to keep track of opening brackets. For each closing bracket, check if it matches the top of the stack.
    // Time Complexity: O(n) - The method iterates through the input string once, where n is the length of the string.
    // Space Complexity: O(n) - The method uses a stack to store the opening brackets, which in the worst case can store all the characters in the input string.
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for(char ch : s.toCharArray()) {

            // If the character is an opening bracket, push it onto the stack.
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            } else {
                // If the character is a closing bracket, and the stack is empty, it means there is no corresponding opening bracket, so the string is not valid.
                if(stack.isEmpty()){
                    return false;
                }

                // Pop the top element from the stack and check if it matches the corresponding opening bracket for the current closing bracket.
                char top = stack.pop();
                if((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')
                ) {
                    return false;
                }
            }
        }

        // If the stack is empty, all opening brackets have been matched with closing brackets, and the string is valid.
        // If the stack is not empty, there are unmatched opening brackets, and the string is not valid.
        return stack.isEmpty();
    }
    
}
