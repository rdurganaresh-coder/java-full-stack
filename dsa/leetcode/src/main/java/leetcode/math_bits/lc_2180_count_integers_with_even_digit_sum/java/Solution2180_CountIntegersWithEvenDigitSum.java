package leetcode.math_bits.lc_2180_count_integers_with_even_digit_sum.java;

// Problem: Count Integers With Even Digit Sum
// Approach 1/1: Count Integers With Even Digit Sum — Clear Logic Explained
// Source: https://leetcode.com/problems/count-integers-with-even-digit-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2180 - Count Integers With Even Digit Sum (Easy)
 *
 * Given a positive integer num, return the number of positive integers less than or equal to num whose
 * digit sums are even.
 *
 * The digit sum of a positive integer is the sum of all its digits.
 *
 * Example 1:
 *
 * Input: num = 4
 * Output: 2
 * Explanation:
 * The only integers less than or equal to 4 whose digit sums are even are 2 and 4.
 *
 * Example 2:
 *
 * Input: num = 30
 * Output: 14
 * Explanation:
 * The 14 integers less than or equal to 30 whose digit sums are even are
 * 2, 4, 6, 8, 11, 13, 15, 17, 19, 20, 22, 24, 26, and 28.
 *
 * Constraints:
 *
 * - 1 <= num <= 1000
 */
public class Solution2180_CountIntegersWithEvenDigitSum {

    // Function to calculate the digit sum of a number
    private int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;  // take last digit
            n /= 10;        // remove last digit
        }
        return sum;
    }

    public int countEven(int num) {

        // Step 1: find digit sum of the last number (num)
        int sum = digitSum(num);

        // Step 2: Apply formula
        // If digit sum is even → answer = num / 2
        // If digit sum is odd  → answer = (num - 1) / 2
        if (sum % 2 == 0) {
            return num / 2;
        } else {
            return (num - 1) / 2;
        }
    }
}
