package leetcode.math_bits.lc_0564_find_the_closest_palindrome.java;

// Problem: Find the Closest Palindrome
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/find-the-closest-palindrome/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #564 - Find the Closest Palindrome (Hard)
 *
 * Given a string n representing an integer, return the closest integer (not including itself), which is a
 * palindrome. If there is a tie, return the smaller one.
 *
 * The closest is defined as the absolute difference minimized between two integers.
 *
 * Example 1:
 *
 * Input: n = "123"
 * Output: "121"
 *
 * Example 2:
 *
 * Input: n = "1"
 * Output: "0"
 * Explanation: 0 and 2 are the closest palindromes but we return the smallest which is 0.
 *
 * Constraints:
 *
 * - 1 <= n.length <= 18
 *
 * - n consists of only digits.
 *
 * - n does not have leading zeros.
 *
 * - n is representing an integer in the range [1, 10^18 - 1].
 */
public class Solution0564_FindTheClosestPalindrome_Approach2 {

    // Convert to palindrome keeping first half constant.
    private long convert(long num) {
        String s = Long.toString(num);
        int n = s.length();
        int l = (n - 1) / 2, r = n / 2;
        char[] sArray = s.toCharArray();
        while (l >= 0) {
            sArray[r++] = sArray[l--];
        }
        return Long.parseLong(new String(sArray));
    }

    // Find the previous palindrome, just smaller than n.
    private long previousPalindrome(long num) {
        long left = 0, right = num;
        long ans = Long.MIN_VALUE;
        while (left <= right) {
            long mid = (right - left) / 2 + left;
            long palin = convert(mid);
            if (palin < num) {
                ans = palin;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    // Find the next palindrome, just greater than n.
    private long nextPalindrome(long num) {
        long left = num, right = (long) 1e18;
        long ans = Long.MIN_VALUE;
        while (left <= right) {
            long mid = (right - left) / 2 + left;
            long palin = convert(mid);
            if (palin > num) {
                ans = palin;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    public String nearestPalindromic(String n) {
        long num = Long.parseLong(n);
        long a = previousPalindrome(num);
        long b = nextPalindrome(num);
        if (Math.abs(a - num) <= Math.abs(b - num)) {
            return Long.toString(a);
        }
        return Long.toString(b);
    }
}
