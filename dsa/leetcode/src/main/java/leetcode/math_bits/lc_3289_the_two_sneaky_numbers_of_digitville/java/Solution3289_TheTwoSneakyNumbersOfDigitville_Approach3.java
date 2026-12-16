package leetcode.math_bits.lc_3289_the_two_sneaky_numbers_of_digitville.java;

// Problem: The Two Sneaky Numbers of Digitville
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3289 - The Two Sneaky Numbers of Digitville (Easy)
 *
 * In the town of Digitville, there was a list of numbers called nums containing integers from 0 to n - 1.
 * Each number was supposed to appear exactly once in the list, however, two mischievous numbers sneaked in
 * an additional time, making the list longer than usual.
 *
 * As the town detective, your task is to find these two sneaky numbers. Return an array of size two
 * containing the two numbers (in any order), so peace can return to Digitville.
 *
 * Example 1:
 *
 * Input: nums = [0,1,1,0]
 *
 * Output: [0,1]
 *
 * Explanation:
 *
 * The numbers 0 and 1 each appear twice in the array.
 *
 * Example 2:
 *
 * Input: nums = [0,3,2,1,3,2]
 *
 * Output: [2,3]
 *
 * Explanation:
 *
 * The numbers 2 and 3 each appear twice in the array.
 *
 * Example 3:
 *
 * Input: nums = [7,1,5,4,3,4,6,0,9,5,8,2]
 *
 * Output: [4,5]
 *
 * Explanation:
 *
 * The numbers 4 and 5 each appear twice in the array.
 *
 * Constraints:
 *
 * - 2 <= n <= 100
 *
 * - nums.length == n + 2
 *
 * - 0 <= nums[i] < n
 *
 * - The input is generated such that nums contains exactly two repeated elements.
 */
public class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3 {

    public int[] getSneakyNumbers(int[] nums) {
        int n = nums.length - 2;
        double sum = 0;
        double squaredSum = 0;
        for (int x : nums) {
            sum += x;
            squaredSum += x * x;
        }
        double sum2 = sum - (n * (n - 1)) / 2.0;
        double squaredSum2 = squaredSum - (n * (n - 1) * (2 * n - 1)) / 6.0;
        int x1 = (int) ((sum2 - Math.sqrt(2 * squaredSum2 - sum2 * sum2)) / 2);
        int x2 = (int) ((sum2 + Math.sqrt(2 * squaredSum2 - sum2 * sum2)) / 2);
        return new int[] { x1, x2 };
    }
}
