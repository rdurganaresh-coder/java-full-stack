package leetcode.math_bits.lc_3463_check_if_digits_are_equal_in_string_after_operations_ii.java;

// Problem: Check If Digits Are Equal in String After Operations II
// Approach 3/3: NCR || Pascal triangle sequence || O(n.logn) || Simple
// Source: https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3463 - Check If Digits Are Equal in String After Operations II (Hard)
 *
 * You are given a string s consisting of digits. Perform the following operation repeatedly until the
 * string has exactly two digits:
 *
 * - For each pair of consecutive digits in s, starting from the first digit, calculate a new digit as the
 * sum of the two digits modulo 10.
 *
 * - Replace s with the sequence of newly calculated digits, maintaining the order in which they are computed.
 *
 * Return true if the final two digits in s are the same; otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "3902"
 *
 * Output: true
 *
 * Explanation:
 *
 * - Initially, s = "3902"
 *
 * - First operation:
 *
 * - (s[0] + s[1]) % 10 = (3 + 9) % 10 = 2
 *
 * - (s[1] + s[2]) % 10 = (9 + 0) % 10 = 9
 *
 * - (s[2] + s[3]) % 10 = (0 + 2) % 10 = 2
 *
 * - s becomes "292"
 *
 * - Second operation:
 *
 * - (s[0] + s[1]) % 10 = (2 + 9) % 10 = 1
 *
 * - (s[1] + s[2]) % 10 = (9 + 2) % 10 = 1
 *
 * - s becomes "11"
 *
 * - Since the digits in "11" are the same, the output is true.
 *
 * Example 2:
 *
 * Input: s = "34789"
 *
 * Output: false
 *
 * Explanation:
 *
 * - Initially, s = "34789".
 *
 * - After the first operation, s = "7157".
 *
 * - After the second operation, s = "862".
 *
 * - After the third operation, s = "48".
 *
 * - Since '4' != '8', the output is false.
 *
 * Constraints:
 *
 * - 3 <= s.length <= 10^5
 *
 * - s consists of only digits.
 */
public class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3 {
     static int nCrMod10(int n, int r) {
        int mod2 = nCrMod2(n, r);
        int mod5 = nCrMod5(n, r);
        return (5 * mod2 + 6 * mod5) % 10;
    }
    
    static int nCrMod2(int n, int r) {
        return ((n & r) == r) ? 1 : 0;
    }
    
    static int nCrMod5(int n, int r) {
        if (r > n) return 0;
        int[] fact = {1, 1, 2, 1, 4};
        int[] invFact = new int[5];
        for (int i = 0; i < 5; i++) {
            invFact[i] = modInverse5(fact[i]);
        }
        int anss = 1;
        while (n > 0 || r > 0) {
            int n_i = n % 5;
            int r_i = r % 5;
            n /= 5;
            r /= 5;
            if (r_i > n_i) return 0;
            int term = fact[n_i];
            term = (int) (((long) term * invFact[r_i]) % 5);
            term = (int) (((long) term * invFact[n_i - r_i]) % 5);
            anss = (anss * term) % 5;
        }
        return anss;
    }
    
    static int modInverse5(int x) {
        return power(x, 3, 5);
    }
    
    static int power(int x, int y, int mod) {
        int res = 1;
        while (y > 0) {
            if ((y & 1) == 1)
                res = (res * x) % mod;
            x = (x * x) % mod;
            y >>= 1;
        }
        return res;
    }
    
    static boolean hasSameDigits(String s) {
        char[] nums = s.toCharArray();
        int n = nums.length;
        int x = n - 2, y = 0;
        int ans = 0;
        for (int i = 0; i < n - 1; i++) {
            int val = nCrMod10(x, y++);
            ans = (ans + ((int)(nums[i] - '0') * val)) % 10;
        }
        int temo = ans;
        y = 0;
        int one = 0;
        for (int i = 1; i < n; i++) {
            int val = nCrMod10(x, y);
            one = (one + ((int)(nums[i] - '0') * val)) % 10;
            y++;
        }
        return temo == one;
    }
}
