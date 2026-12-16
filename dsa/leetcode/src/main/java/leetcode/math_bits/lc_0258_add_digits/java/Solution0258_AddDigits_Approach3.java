package leetcode.math_bits.lc_0258_add_digits.java;

// Problem: Add Digits
// Approach 3/3: 💻⌛(C++/Python3/Java/Js)⌛💻 BEATS 100%⚡✅| EASY SOLUTION EXPLANATION🧠
// Source: https://leetcode.com/problems/add-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #258 - Add Digits (Easy)
 *
 * Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.
 *
 * Example 1:
 *
 * Input: num = 38
 * Output: 2
 * Explanation: The process is
 * 38 --> 3 + 8 --> 11
 * 11 --> 1 + 1 --> 2
 * Since 2 has only one digit, return it.
 *
 * Example 2:
 *
 * Input: num = 0
 * Output: 0
 *
 * Constraints:
 *
 * - 0 <= num <= 2^31 - 1
 *
 * Follow up: Could you do it without any loop/recursion in O(1) runtime?
 */
public class Solution0258_AddDigits_Approach3 {
    public int addDigits(int num){
        if(num==0) return 0;
        else if(num%9==0) return 9;
        else return num%9;
        
    }
}
