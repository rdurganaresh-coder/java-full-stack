package leetcode.stacks_queues.lc_1003_check_if_word_is_valid_after_substitutions.java;

// Problem: Check If Word Is Valid After Substitutions
// Approach 2/3: Stack Solution
// Source: https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1003 - Check If Word Is Valid After Substitutions (Medium)
 *
 * Given a string s, determine if it is valid.
 *
 * A string s is valid if, starting with an empty string t = "", you can transform t into s after performing
 * the following operation any number of times:
 *
 * - Insert string "abc" into any position in t. More formally, t becomes t_left + "abc" + t_right, where t
 * == t_left + t_right. Note that t_left and t_right may be empty.
 *
 * Return true if s is a valid string, otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "aabcbc"
 * Output: true
 * Explanation:
 * "" -> "abc" -> "aabcbc"
 * Thus, "aabcbc" is valid.
 *
 * Example 2:
 *
 * Input: s = "abcabcababcc"
 * Output: true
 * Explanation:
 * "" -> "abc" -> "abcabc" -> "abcabcabc" -> "abcabcababcc"
 * Thus, "abcabcababcc" is valid.
 *
 * Example 3:
 *
 * Input: s = "abccba"
 * Output: false
 * Explanation: It is impossible to get "abccba" using the operation.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 2 * 10^4
 *
 * - s consists of letters 'a', 'b', and 'c'
 */
public class Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2 {
    public boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        
        for (char c:s.toCharArray()){
            stack.push(c);
            if(stack.size()>=3) {
                char c3=stack.pop();
                char c2=stack.pop();
                char c1=stack.pop();  
                if(c1=='a'&&c2=='b'&&c3=='c'){
                    continue;
                }
                else{
                    stack.push(c1);
                    stack.push(c2);
                    stack.push(c3);
                }
            }
        }
        
        return stack.isEmpty();
    }
}
