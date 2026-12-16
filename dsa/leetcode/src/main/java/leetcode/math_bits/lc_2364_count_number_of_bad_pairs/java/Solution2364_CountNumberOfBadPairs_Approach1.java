package leetcode.math_bits.lc_2364_count_number_of_bad_pairs.java;

// Problem: Count Number of Bad Pairs
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-number-of-bad-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2364 - Count Number of Bad Pairs (Medium)
 *
 * You are given a 0-indexed integer array nums. A pair of indices (i, j) is a bad pair if i < j and j - i
 * != nums[j] - nums[i].
 *
 * Return the total number of bad pairs in nums.
 *
 * Example 1:
 *
 * Input: nums = [4,1,3,3]
 * Output: 5
 * Explanation: The pair (0, 1) is a bad pair since 1 - 0 != 1 - 4.
 * The pair (0, 2) is a bad pair since 2 - 0 != 3 - 4, 2 != -1.
 * The pair (0, 3) is a bad pair since 3 - 0 != 3 - 4, 3 != -1.
 * The pair (1, 2) is a bad pair since 2 - 1 != 3 - 1, 1 != 2.
 * The pair (2, 3) is a bad pair since 3 - 2 != 3 - 3, 1 != 0.
 * There are a total of 5 bad pairs, so we return 5.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,5]
 * Output: 0
 * Explanation: There are no bad pairs.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 */
public class Solution2364_CountNumberOfBadPairs_Approach1 {

    public long countBadPairs(int[] nums) {
        long badPairs = 0;
        Map<Integer, Integer> diffCount = new HashMap<>();

        for (int pos = 0; pos < nums.length; pos++) {
            int diff = pos - nums[pos];

            // Count of previous positions with same difference
            int goodPairsCount = diffCount.getOrDefault(diff, 0);

            // Total possible pairs minus good pairs = bad pairs
            badPairs += pos - goodPairsCount;

            // Update count of positions with this difference
            diffCount.put(diff, goodPairsCount + 1);
        }

        return badPairs;
    }
}
