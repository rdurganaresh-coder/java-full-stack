package leetcode.math_bits.lc_2520_count_the_digits_that_divide_a_number.java;

// Problem: Count the Digits That Divide a Number
// Approach 1/2: Clean ✅ | Only 8 Lines ✍️ | Beats 100% 🚀 | Easy Explanation 🧠 | Beginner-Friendly 👶
// Source: https://leetcode.com/problems/count-the-digits-that-divide-a-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2520 - Count the Digits That Divide a Number (Easy)
 *
 * Given an integer num, return the number of digits in num that divide num.
 *
 * An integer val divides nums if nums % val == 0.
 *
 * Example 1:
 *
 * Input: num = 7
 * Output: 1
 * Explanation: 7 divides itself, hence the answer is 1.
 *
 * Example 2:
 *
 * Input: num = 121
 * Output: 2
 * Explanation: 121 is divisible by 1, but not 2. Since 1 occurs twice as a digit, we return 2.
 *
 * Example 3:
 *
 * Input: num = 1248
 * Output: 4
 * Explanation: 1248 is divisible by all of its digits, hence the answer is 4.
 *
 * Constraints:
 *
 * - 1 <= num <= 10^9
 *
 * - num does not contain 0 as one of its digits.
 */
public class Solution2520_CountTheDigitsThatDivideANumber_Approach1 {
    public int countDigits(int num) {
        int count = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            if (digit != 0 && num % digit == 0) {
                count++;
            }
            temp /= 10;
        }

        return count;
    }
}
