package leetcode.arrays.lc_1893_check_if_all_the_integers_in_a_range_are_covered.java;

// Problem: Check if All the Integers in a Range Are Covered
// Approach 1/1: Beats 100% 🚀 | O(51) prefix‑sum sweep (diff array)
// Source: https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1893 - Check if All the Integers in a Range Are Covered (Easy)
 *
 * You are given a 2D integer array ranges and two integers left and right. Each ranges[i] = [start_i,
 * end_i] represents an inclusive interval between start_i and end_i.
 *
 * Return true if each integer in the inclusive range [left, right] is covered by at least one interval in
 * ranges. Return false otherwise.
 *
 * An integer x is covered by an interval ranges[i] = [start_i, end_i] if start_i <= x <= end_i.
 *
 * Example 1:
 *
 * Input: ranges = [[1,2],[3,4],[5,6]], left = 2, right = 5
 * Output: true
 * Explanation: Every integer between 2 and 5 is covered:
 * - 2 is covered by the first range.
 * - 3 and 4 are covered by the second range.
 * - 5 is covered by the third range.
 *
 * Example 2:
 *
 * Input: ranges = [[1,10],[10,20]], left = 21, right = 21
 * Output: false
 * Explanation: 21 is not covered by any range.
 *
 * Constraints:
 *
 * - 1 <= ranges.length <= 50
 *
 * - 1 <= start_i <= end_i <= 50
 *
 * - 1 <= left <= right <= 50
 */
public class Solution1893_CheckIfAllTheIntegersInARangeAreCovered {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int[] diff = new int[52];              // 1..50 plus r+1
        for (int[] seg : ranges) {
            diff[seg[0]]++;
            diff[seg[1] + 1]--;
        }
        int cover = 0;
        for (int x = 1; x <= 50; x++) {
            cover += diff[x];
            if (x >= left && x <= right && cover == 0) return false;
            if (x == right) return true;
        }
        return true;
    }
}
