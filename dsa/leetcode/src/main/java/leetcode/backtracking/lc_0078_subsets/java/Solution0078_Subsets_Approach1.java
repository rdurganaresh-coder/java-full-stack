package leetcode.backtracking.lc_0078_subsets.java;

// Problem: Subsets
// Approach 1/3: Official Editorial #1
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
public class Solution0078_Subsets_Approach1 {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> output = new ArrayList();
        output.add(new ArrayList());

        for (int num : nums) {
            List<List<Integer>> newSubsets = new ArrayList();
            for (List<Integer> curr : output) {
                List<Integer> temp = new ArrayList(curr);
                temp.add(num);
                newSubsets.add(temp);
            }
            for (List<Integer> curr : newSubsets) {
                output.add(curr);
            }
        }
        return output;
    }
}
