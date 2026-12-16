package leetcode.two_pointers.lc_2396_strictly_palindromic_number.java;

// Problem: Strictly Palindromic Number
// Approach 1/3: ✨ Clean & Simple | 💡 Easy Explanation | 📝 One Liner | 🚀 Beats 100% | 👶 Beginner Friendly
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
public class Solution2396_StrictlyPalindromicNumber_Approach1 {
    public boolean isStrictlyPalindromic(int n) {
        for (int i = 2; i <= n - 2; i++) {
            int temp = n;
            String digits = "";
            while (temp > 0) {
                int rem = temp % i;
                digits = rem + digits;
                temp /= i;
            }
            String rev = new StringBuilder(digits).reverse().toString();
            if (!digits.equals(rev)) return false;
        }
        return true;
    }
}
