package leetcode.math_bits.lc_1295_find_numbers_with_even_number_of_digits.java;

// Problem: Find Numbers with Even Number of Digits
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1295 - Find Numbers with Even Number of Digits (Easy)
 *
 * Given an array nums of integers, return how many of them contain an even number of digits.
 *
 * Example 1:
 *
 * Input: nums = [12,345,2,6,7896]
 * Output: 2
 * Explanation:
 * 12 contains 2 digits (even number of digits).
 * 345 contains 3 digits (odd number of digits).
 * 2 contains 1 digit (odd number of digits).
 * 6 contains 1 digit (odd number of digits).
 * 7896 contains 4 digits (even number of digits).
 * Therefore only 12 and 7896 contain an even number of digits.
 *
 * Example 2:
 *
 * Input: nums = [555,901,482,1771]
 * Output: 1
 * Explanation:
 * Only 1771 contains an even number of digits.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 500
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1 {
    // Helper function to check if the number of digits is even
    private boolean hasEvenDigits(int num) {
        int digitCount = 0;
        while (num != 0) {
            digitCount++;
            num /= 10;
        }
        return (digitCount & 1) == 0;
    }

    public int findNumbers(int[] nums) {
        // Counter to count the number of even digit integers
        int evenDigitCount = 0;

        for (int num : nums) {
            if (hasEvenDigits(num))
                evenDigitCount++;
        }

        return evenDigitCount;
    }
}
