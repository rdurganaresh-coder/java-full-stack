package leetcode.stacks_queues.lc_2390_removing_stars_from_a_string.java;

// Problem: Removing Stars From a String
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/removing-stars-from-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2390 - Removing Stars From a String (Medium)
 *
 * You are given a string s, which contains stars *.
 *
 * In one operation, you can:
 *
 * - Choose a star in s.
 *
 * - Remove the closest non-star character to its left, as well as remove the star itself.
 *
 * Return the string after all stars have been removed.
 *
 * Note:
 *
 * - The input will be generated such that the operation is always possible.
 *
 * - It can be shown that the resulting string will always be unique.
 *
 * Example 1:
 *
 * Input: s = "leet**cod*e"
 * Output: "lecoe"
 * Explanation: Performing the removals from left to right:
 * - The closest character to the 1^st star is 't' in "leet**cod*e". s becomes "lee*cod*e".
 * - The closest character to the 2^nd star is 'e' in "lee*cod*e". s becomes "lecod*e".
 * - The closest character to the 3^rd star is 'd' in "lecod*e". s becomes "lecoe".
 * There are no more stars, so we return "lecoe".
 *
 * Example 2:
 *
 * Input: s = "erase*****"
 * Output: ""
 * Explanation: The entire string is removed, so we return an empty string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters and stars *.
 *
 * - The operation above can be performed on s.
 */
public class Solution2390_RemovingStarsFromAString {
    public String removeStars(String s) {

        // Create a new stack to keep track of characters encountered so far
        Stack<Character> stk = new Stack<>();
        
        // Iterate over each character in the input string
        for (char c : s.toCharArray()) {
            // If the current character is a star,
            // remove the topmost character from the stack
            if (c == '*') {
                stk.pop();
            }
            // If the current character is not a star, add it to the stack
            else {
                stk.push(c);
            }
        }
        
        // StringBuilder to store the characters in the stack
        StringBuilder sb = new StringBuilder();
        for (char c : stk) {
            sb.append(c);
        }
        
        // Convert the StringBuilder to a string and return it as the output
        return sb.toString();
    }
}
