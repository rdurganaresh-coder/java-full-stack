package leetcode.backtracking.lc_0078_subsets.java;

// Problem: Subsets
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/subsets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #78 - Subsets (Medium)
 *
 * Given an integer array nums of unique elements, return all possible subsets (the power set).
 *
 * The solution set must not contain duplicate subsets. Return the solution in any order.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 * Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
 *
 * Example 2:
 *
 * Input: nums = [0]
 * Output: [[],[0]]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10
 *
 * - -10 <= nums[i] <= 10
 *
 * - All the numbers of nums are unique.
 */
public class Solution0078_Subsets_Approach3 {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> output = new ArrayList();
        int n = nums.length;

        for (int i = (int) Math.pow(2, n); i < (int) Math.pow(2, n + 1); ++i) {
            // generate bitmask, from 0..00 to 1..11
            String bitmask = Integer.toBinaryString(i).substring(1);

            // append subset corresponding to that bitmask
            List<Integer> curr = new ArrayList();
            for (int j = 0; j < n; ++j) {
                if (bitmask.charAt(j) == '1') curr.add(nums[j]);
            }
            output.add(curr);
        }
        return output;
    }
}
