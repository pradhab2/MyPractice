package LeetCode;
/* Leet Code 40
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
An input string is valid if:
Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.
Example 1:
Input: s = "()"
Output: true
Example 2:
Input: s = "()[]{}"
Output: true
Example 3:
Input: s = "(]"
Output: false
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidParenthesis {
    public boolean isValid(String s) {
        Stack<Character> stk= new Stack<>();

//         Input: s = "()[]{}"
        for (char c: s.toCharArray()){
            if (c == '{') stk.push('}');
            else if (c == '[') stk.push(']');
            else if (c == '(') stk.push(')');
            else if (stk.empty() || stk.pop() != c){
                return false;
            }
        }

 return stk.empty();
    }

    public static void main(String[] args) {
        ValidParenthesis vp=new ValidParenthesis();
        System.out.println(vp.isValid("[]{}()"));
    }
}
