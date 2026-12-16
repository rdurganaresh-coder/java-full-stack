package leetcode.math_bits.lc_0201_bitwise_and_of_numbers_range.java;

// Problem: Bitwise AND of Numbers Range
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/bitwise-and-of-numbers-range/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #201 - Bitwise AND of Numbers Range (Medium)
 *
 * Given two integers left and right that represent the range [left, right], return the bitwise AND of all
 * numbers in this range, inclusive.
 *
 * Example 1:
 *
 * Input: left = 5, right = 7
 * Output: 4
 *
 * Example 2:
 *
 * Input: left = 0, right = 0
 * Output: 0
 *
 * Example 3:
 *
 * Input: left = 1, right = 2147483647
 * Output: 0
 *
 * Constraints:
 *
 * - 0 <= left <= right <= 2^31 - 1
 */
public class Solution0201_BitwiseAndOfNumbersRange {
    public int rangeBitwiseAnd(int left, int right) {
        int i = 0;
        while(left != right){
            left = left >> 1;
            right = right >> 1;
            i += 1;
        }
        return left << i;
    }
}
