package leetcode.math_bits.lc_0009_palindrome_number.java;

// Problem: Palindrome Number
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/palindrome-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #9 - Palindrome Number (Easy)
 *
 * Given an integer x, return true if x is a palindrome, and false otherwise.
 *
 * Example 1:
 *
 * Input: x = 121
 * Output: true
 * Explanation: 121 reads as 121 from left to right and from right to left.
 *
 * Example 2:
 *
 * Input: x = -121
 * Output: false
 * Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not
 * a palindrome.
 *
 * Example 3:
 *
 * Input: x = 10
 * Output: false
 * Explanation: Reads 01 from right to left. Therefore it is not a palindrome.
 *
 * Constraints:
 *
 * - -2^31 <= x <= 2^31 - 1
 *
 * Follow up: Could you solve it without converting the integer to a string?
 */
public class Solution0009_PalindromeNumber_Approach3 {
    public boolean isPalindrome(int x) {
        if(x < 0) return false;
        
        long div = 1;
        while(x >= 10 * div)
            div *= 10;
        
        while(x > 0) {
            if(x / div != x % 10) return false;
            x = (int)((x % div) / 10);
            div = div / 100;
        }
        return true;
    }
}
