package leetcode.math_bits.lc_0009_palindrome_number.java;

// Problem: Palindrome Number
// Approach 2/3: 💌EASYYYYY CODE✅🍨CLEAR & SIMPLE EXPLANATION || BEATS 💯🗝️[C++/Java/Py3/JS]⚡💌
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
public class Solution0009_PalindromeNumber_Approach2 {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }return x == reversedHalf || x == reversedHalf / 10;
    }
}
