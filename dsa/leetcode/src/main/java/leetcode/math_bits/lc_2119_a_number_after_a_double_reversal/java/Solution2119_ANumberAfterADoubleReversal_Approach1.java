package leetcode.math_bits.lc_2119_a_number_after_a_double_reversal.java;

// Problem: A Number After a Double Reversal
// Approach 1/3: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations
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
public class Solution2119_ANumberAfterADoubleReversal_Approach1 {
    public boolean isSameAfterReversals(int num) { // This is the main function. It takes an integer 'num' as input.

        if (num == 0) { // First, let's handle a special case: if the number is 0...
            return true;  // ...reversing it twice will still give you 0! So, it's the same. 😊
        }

        return num % 10 != 0; // Now, for the interesting part!
                               // This checks if the last digit of 'num' is *not* zero.
                               // If it's not zero, it means the number doesn't end with a zero.
                               // In that case, reversing it twice will give you the original number back! 🥳
                               // If it *does* end in a zero, reversing will cut off those zeros.
                               // Reversing it again won't bring them back, so it won't be the same.
    }
}
