package leetcode.math_bits.lc_2578_split_with_minimum_sum.java;

// Problem: Split With Minimum Sum
// Approach 1/1: 🌟🔥 Very Easy Java Solution - 100% BEATS ✅🚀💯
// Source: https://leetcode.com/problems/split-with-minimum-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2578 - Split With Minimum Sum (Easy)
 *
 * Given a positive integer num, split it into two non-negative integers num1 and num2 such that:
 *
 * - The concatenation of num1 and num2 is a permutation of num.
 *
 * - In other words, the sum of the number of occurrences of each digit in num1 and num2 is equal to the
 * number of occurrences of that digit in num.
 *
 * - num1 and num2 can contain leading zeros.
 *
 * Return the minimum possible sum of num1 and num2.
 *
 * Notes:
 *
 * - It is guaranteed that num does not contain any leading zeros.
 *
 * - The order of occurrence of the digits in num1 and num2 may differ from the order of occurrence of num.
 *
 * Example 1:
 *
 * Input: num = 4325
 * Output: 59
 * Explanation: We can split 4325 so that num1 is 24 and num2 is 35, giving a sum of 59. We can prove that
 * 59 is indeed the minimal possible sum.
 *
 * Example 2:
 *
 * Input: num = 687
 * Output: 75
 * Explanation: We can split 687 so that num1 is 68 and num2 is 7, which would give an optimal sum of 75.
 *
 * Constraints:
 *
 * - 10 <= num <= 10^9
 */
public class Solution2578_SplitWithMinimumSum {
    public int splitNum(int num) {
        // Convert the number to a character array
        char[] arr = String.valueOf(num).toCharArray();
        
        // Sort the array to get digits in ascending order
        Arrays.sort(arr);
        
        int num1 = 0, num2 = 0, n = arr.length;
        
        // Distribute digits alternatively into num1 and num2
        for (int i = 0, j = 1; i < n; i += 2, j += 2) {
            num1 = num1 * 10 + (arr[i] - '0');  // Add digit at even index to num1
            if (j < n)
                num2 = num2 * 10 + (arr[j] - '0');  // Add digit at odd index to num2
        }
        
        // Return the sum of both numbers
        return num1 + num2;
    }
}
