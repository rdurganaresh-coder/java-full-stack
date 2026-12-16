package leetcode.backtracking.lc_0090_subsets_ii.java;

// Problem: Subsets II
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/subsets-ii/

import java.util.*;

// Similar to subsets 1. Here, we'll just take care of the duplicates.
/**
 * [PROBLEM STATEMENT]
 * #90 - Subsets II (Medium)
 *
 * Given an integer array nums that may contain duplicates, return all possible subsets (the power set).
 *
 * The solution set must not contain duplicate subsets. Return the solution in any order.
 *
 * Example 1:
 *
 * Input: nums = [1,2,2]
 * Output: [[],[1],[1,2],[1,2,2],[2],[2,2]]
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
 */
public class Solution0090_SubsetsIi_Approach2 {

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        subSet(nums, 0, ans, list);
        return ans;
    }

    public void subSet(
        int[] nums,
        int idx,
        List<List<Integer>> ans,
        List<Integer> list
    ) {
        ans.add(new ArrayList<>(list));

        for (int i = idx; i < nums.length; i++) {
            //skip the duplicate elements
            if (i > idx && nums[i] == nums[i - 1]) continue;
            list.add(nums[i]);
            subSet(nums, i + 1, ans, list);
            list.remove(list.size() - 1);
        }
    }
}
