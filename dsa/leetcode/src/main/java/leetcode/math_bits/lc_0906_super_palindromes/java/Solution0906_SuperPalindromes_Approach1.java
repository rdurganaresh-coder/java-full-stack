package leetcode.math_bits.lc_0906_super_palindromes.java;

// Problem: Super Palindromes
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/super-palindromes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #906 - Super Palindromes (Hard)
 *
 * Let's say a positive integer is a super-palindrome if it is a palindrome, and it is also the square of a
 * palindrome.
 *
 * Given two positive integers left and right represented as strings, return the number of super-palindromes
 * integers in the inclusive range [left, right].
 *
 * Example 1:
 *
 * Input: left = "4", right = "1000"
 * Output: 4
 * Explanation: 4, 9, 121, and 484 are superpalindromes.
 * Note that 676 is not a superpalindrome: 26 * 26 = 676, but 26 is not a palindrome.
 *
 * Example 2:
 *
 * Input: left = "1", right = "2"
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= left.length, right.length <= 18
 *
 * - left and right consist of only digits.
 *
 * - left and right cannot have leading zeros.
 *
 * - left and right represent integers in the range [1, 10^18 - 1].
 *
 * - left is less than or equal to right.
 */
public class Solution0906_SuperPalindromes_Approach1 {
    public int superpalindromesInRange(String sL, String sR) {
        long L = Long.valueOf(sL);
        long R = Long.valueOf(sR);
        int MAGIC = 100000;
        int ans = 0;

        // count odd length;
        for (int k = 1; k < MAGIC; ++k) {
            StringBuilder sb = new StringBuilder(Integer.toString(k));
            for (int i = sb.length() - 2; i >= 0; --i)
                sb.append(sb.charAt(i));
            long v = Long.valueOf(sb.toString());
            v *= v;
            if (v > R) break;
            if (v >= L && isPalindrome(v)) ans++;
        }

        // count even length;
        for (int k = 1; k < MAGIC; ++k) {
            StringBuilder sb = new StringBuilder(Integer.toString(k));
            for (int i = sb.length() - 1; i >= 0; --i)
                sb.append(sb.charAt(i));
            long v = Long.valueOf(sb.toString());
            v *= v;
            if (v > R) break;
            if (v >= L && isPalindrome(v)) ans++;
        }

        return ans;
    }

    public boolean isPalindrome(long x) {
        return x == reverse(x);
    }

    public long reverse(long x) {
        long ans = 0;
        while (x > 0) {
            ans = 10 * ans + x % 10;
            x /= 10;
        }

        return ans;
    }
}
