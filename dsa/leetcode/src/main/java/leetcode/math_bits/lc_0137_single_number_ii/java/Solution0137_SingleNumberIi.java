package leetcode.math_bits.lc_0137_single_number_ii.java;

// Problem: Single Number II
// Approach 1/1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
// Source: https://leetcode.com/problems/single-number-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #137 - Single Number II (Medium)
 *
 * Given an integer array nums where every element appears three times except for one, which appears exactly
 * once. Find the single element and return it.
 *
 * You must implement a solution with a linear runtime complexity and use only constant extra space.
 *
 * Example 1:
 *
 * Input: nums = [2,2,3,2]
 * Output: 3
 *
 * Example 2:
 *
 * Input: nums = [0,1,0,1,0,1,99]
 * Output: 99
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 3 * 10^4
 *
 * - -2^31 <= nums[i] <= 2^31 - 1
 *
 * - Each element in nums appears exactly three times except for one element which appears once.
 */
public class Solution0137_SingleNumberIi {
 public int singleNumber(int[] nums) {
  int ones = 0, twos = 0;
  for (int num : nums) {
   ones = (ones ^ num) & ~twos;
   twos = (twos ^ num) & ~ones;
  }
  return ones;
 }
}
