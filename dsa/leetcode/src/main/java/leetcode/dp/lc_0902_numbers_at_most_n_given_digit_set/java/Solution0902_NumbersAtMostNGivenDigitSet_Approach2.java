package leetcode.dp.lc_0902_numbers_at_most_n_given_digit_set.java;

// Problem: Numbers At Most N Given Digit Set
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/numbers-at-most-n-given-digit-set/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #902 - Numbers At Most N Given Digit Set (Hard)
 *
 * Given an array of digits which is sorted in non-decreasing order. You can write numbers using each
 * digits[i] as many times as we want. For example, if digits = ['1','3','5'], we may write numbers such as
 * '13', '551', and '1351315'.
 *
 * Return the number of positive integers that can be generated that are less than or equal to a given integer n.
 *
 * Example 1:
 *
 * Input: digits = ["1","3","5","7"], n = 100
 * Output: 20
 * Explanation:
 * The 20 numbers that can be written are:
 * 1, 3, 5, 7, 11, 13, 15, 17, 31, 33, 35, 37, 51, 53, 55, 57, 71, 73, 75, 77.
 *
 * Example 2:
 *
 * Input: digits = ["1","4","9"], n = 1000000000
 * Output: 29523
 * Explanation:
 * We can write 3 one digit numbers, 9 two digit numbers, 27 three digit numbers,
 * 81 four digit numbers, 243 five digit numbers, 729 six digit numbers,
 * 2187 seven digit numbers, 6561 eight digit numbers, and 19683 nine digit numbers.
 * In total, this is 29523 integers that can be written using the digits array.
 *
 * Example 3:
 *
 * Input: digits = ["7"], n = 8
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= digits.length <= 9
 *
 * - digits[i].length == 1
 *
 * - digits[i] is a digit from '1' to '9'.
 *
 * - All the values in digits are unique.
 *
 * - digits is sorted in non-decreasing order.
 *
 * - 1 <= n <= 10^9
 */
public class Solution0902_NumbersAtMostNGivenDigitSet_Approach2 {
    public int atMostNGivenDigitSet(String[] D, int N) {
        int B = D.length; // bijective-base B
        char[] ca = String.valueOf(N).toCharArray();
        int K = ca.length;
        int[] A = new int[K];
        int t = 0;

        for (char c: ca) {
            int c_index = 0;  // Largest such that c >= D[c_index - 1]
            boolean match = false;
            for (int i = 0; i < B; ++i) {
                if (c >= D[i].charAt(0))
                    c_index = i+1;
                if (c == D[i].charAt(0))
                    match = true;
            }

            A[t++] = c_index;
            if (match) continue;

            if (c_index == 0) { // subtract 1
                for (int j = t-1; j > 0; --j) {
                    if (A[j] > 0) break;
                    A[j] += B;
                    A[j-1]--;
                }
            }

            while (t < K)
                A[t++] = B;
            break;
        }

        int ans = 0;
        for (int x: A)
            ans = ans * B + x;
        return ans;
    }
}
