package leetcode.math_bits.lc_2119_a_number_after_a_double_reversal.java;

// Problem: A Number After a Double Reversal
// Approach 2/3: Clean ✅ | Simple ✨ | Beats 💯% | One-Liner 📝| O(1) Complexity | Easy to Understand 💡 
// Source: https://leetcode.com/problems/a-number-after-a-double-reversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2119 - A Number After a Double Reversal (Easy)
 *
 * Reversing an integer means to reverse all its digits.
 *
 * - For example, reversing 2021 gives 1202. Reversing 12300 gives 321 as the leading zeros are not retained.
 *
 * Given an integer num, reverse num to get reversed1, then reverse reversed1 to get reversed2. Return true
 * if reversed2 equals num. Otherwise return false.
 *
 * Example 1:
 *
 * Input: num = 526
 * Output: true
 * Explanation: Reverse num to get 625, then reverse 625 to get 526, which equals num.
 *
 * Example 2:
 *
 * Input: num = 1800
 * Output: false
 * Explanation: Reverse num to get 81, then reverse 81 to get 18, which does not equal num.
 *
 * Example 3:
 *
 * Input: num = 0
 * Output: true
 * Explanation: Reverse num to get 0, then reverse 0 to get 0, which equals num.
 *
 * Constraints:
 *
 * - 0 <= num <= 10^6
 */
public class Solution2119_ANumberAfterADoubleReversal_Approach2 {
    int reverse(int num) {
        int temp = num;
        int rem = 0;
        while (temp > 0) {
            rem = rem * 10 + temp % 10;
            temp /= 10;
        }
        return rem;
    }

    public boolean isSameAfterReversals(int num) {
        return reverse(reverse(num)) == num;
    }
}
