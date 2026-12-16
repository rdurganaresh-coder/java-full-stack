package leetcode.math_bits.lc_1523_count_odd_numbers_in_an_interval_range.java;

// Problem: Count Odd Numbers in an Interval Range
// Approach 3/3: Count Odd Numbers in an Interval Range | 100% Beats | Java | C++ | Python3
// Source: https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1523 - Count Odd Numbers in an Interval Range (Easy)
 *
 * Given two non-negative integers low and high. Return the count of odd numbers between low and high
 * (inclusive).
 *
 * Example 1:
 *
 * Input: low = 3, high = 7
 * Output: 3
 * Explanation: The odd numbers between 3 and 7 are [3,5,7].
 *
 * Example 2:
 *
 * Input: low = 8, high = 10
 * Output: 1
 * Explanation: The odd numbers between 8 and 10 are [9].
 *
 * Constraints:
 *
 * - 0 <= low <= high <= 10^9
 */
public class Solution1523_CountOddNumbersInAnIntervalRange_Approach3 {
    public int countOdds(int low, int high) {
       int nums=high-low+1;
       if(low%2!=0 && high%2!=0) return nums/2 + 1;
       else return nums/2;
    }
}
