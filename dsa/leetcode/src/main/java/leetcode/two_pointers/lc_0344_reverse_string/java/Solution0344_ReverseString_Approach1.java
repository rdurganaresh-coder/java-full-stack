package leetcode.two_pointers.lc_0344_reverse_string.java;

// Problem: Reverse String
// Approach 1/3: 🚀 Best Optimal Solution | O(n) | Java | C++ | Python | JavaScript.
// Source: https://leetcode.com/problems/reverse-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #344 - Reverse String (Easy)
 *
 * Write a function that reverses a string. The input string is given as an array of characters s.
 *
 * You must do this by modifying the input array in-place with O(1) extra memory.
 *
 * Example 1:
 *
 * Input: s = ["h","e","l","l","o"]
 * Output: ["o","l","l","e","h"]
 *
 * Example 2:
 *
 * Input: s = ["H","a","n","n","a","h"]
 * Output: ["h","a","n","n","a","H"]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is a printable ascii character.
 */
public class Solution0344_ReverseString_Approach1 {
    public void reverseString(char[] s) {

        int start = 0;
        int end = s.length - 1;

        while(start <= end){

            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;

            start++;
            end--;
        }
    }
}
