package leetcode.math_bits.lc_3463_check_if_digits_are_equal_in_string_after_operations_ii.java;

// Problem: Check If Digits Are Equal in String After Operations II
// Approach 2/3: ✔️ Easiest Solution & Beginner Friendly ✔️ | 🌟 O(N * Log(N)) 🌟 |🔥 Modular Arithmetic + Greedy 🔥 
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
public class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2 
{
    public boolean hasSameDigits(String s) 
    {
        // Step 1: Initialize Variables
        int size = s.length();
        int X = size - 2;
        int x = 0, y = 0;

        // Step 2: Compute Alternating Sum Using Binomial Coefficients
        for (int j = 0; j <= X; j++) 
        {
            int coeff = binomialMod10(X, j);
            x = (x + coeff * (s.charAt(j) - '0')) % 10;
            y = (y + coeff * (s.charAt(j + 1) - '0')) % 10;
        }

        // Step 3: Compare Alternating Sums
        return x == y;
    }

    // Step 4: Compute Binomial Coefficient Modulo 10
    private int binomialMod10(int n, int k) 
    {
        int i = binomialMod2(n, k);
        int j = binomialMod5(n, k);

        for (int x = 0; x < 10; x++) 
        {
            if (x % 2 == i && x % 5 == j) 
            {
                return x;
            }
        }
        return 0;
    }

    // Step 5: Compute Binomial Coefficient Modulo 2
    private int binomialMod2(int n, int k) 
    {
        return ((n & k) == k) ? 1 : 0;
    }

    // Step 6: Compute Binomial Coefficient Modulo 5 Using Lookup Table
    private int binomialMod5(int n, int k) 
    {
        int[][] tuples = {{1}, {1, 1}, {1, 2, 1}, {1, 3, 3, 1}, {1, 4, 1, 4, 1}};
        int result = 1;

        while (n > 0 || k > 0) 
        {
            int nthd = n % 5;
            int kthd = k % 5;

            if (kthd > nthd) return 0;

            result = (result * tuples[nthd][kthd]) % 5;
            n /= 5;
            k /= 5;
        }
        return result;
    }
}
