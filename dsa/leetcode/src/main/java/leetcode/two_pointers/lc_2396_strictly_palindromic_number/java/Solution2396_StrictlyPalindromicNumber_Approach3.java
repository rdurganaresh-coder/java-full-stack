package leetcode.two_pointers.lc_2396_strictly_palindromic_number.java;

// Problem: Strictly Palindromic Number
// Approach 3/3: 🚀 Actual Solution || Not just a return false 🔥🔥
// Source: https://leetcode.com/problems/strictly-palindromic-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2396 - Strictly Palindromic Number (Medium)
 *
 * An integer n is strictly palindromic if, for every base b between 2 and n - 2 (inclusive), the string
 * representation of the integer n in base b is palindromic.
 *
 * Given an integer n, return true if n is strictly palindromic and false otherwise.
 *
 * A string is palindromic if it reads the same forward and backward.
 *
 * Example 1:
 *
 * Input: n = 9
 * Output: false
 * Explanation: In base 2: 9 = 1001 (base 2), which is palindromic.
 * In base 3: 9 = 100 (base 3), which is not palindromic.
 * Therefore, 9 is not strictly palindromic so we return false.
 * Note that in bases 4, 5, 6, and 7, n = 9 is also not palindromic.
 *
 * Example 2:
 *
 * Input: n = 4
 * Output: false
 * Explanation: We only consider base 2: 4 = 100 (base 2), which is not palindromic.
 * Therefore, we return false.
 *
 * Constraints:
 *
 * - 4 <= n <= 10^5
 */
public class Solution2396_StrictlyPalindromicNumber_Approach3 {
    public String convertToBase(int n, int base) {
        String s = "0123456789";
        StringBuilder result = new StringBuilder();
        while (n > 0) {
            int rem = n % base;
            result.append(s.charAt(rem));
            n /= base;
        }
        return result.reverse().toString();
    }
    
    public boolean palindrome(String s) {
        int l = 0;
        int h = s.length() - 1;
        while (l <= h) {
            if (s.charAt(l) != s.charAt(h)) {
                return false;
            }
            l++;
            h--;
        }
        return true;
    }
    
    public boolean isStrictlyPalindromic(int n) {
        for (int base = 2; base <= n - 2; base++) {
            String result = convertToBase(n, base);
            if (!palindrome(result)) return false;
        }
        return true;
    }
}
